package ru.mephi.hbs.booking.service;

import jakarta.annotation.Nonnull;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.mephi.hbs.booking.exception.BusinessLogicException;
import ru.mephi.hbs.booking.mapper.ToApiMapper;
import ru.mephi.hbs.booking.model.api.request.CreateUserApiRequest;
import ru.mephi.hbs.booking.model.api.response.CreateUserApiResponse;
import ru.mephi.hbs.booking.model.sql.request.CreateUserSqlRequest;
import ru.mephi.hbs.booking.model.sql.response.CreateUserSqlResponse;
import ru.mephi.hbs.booking.repository.CreateUserRepository;
import ru.mephi.hbs.booking.repository.LockUsernameRepository;

import static lombok.AccessLevel.PRIVATE;
import static ru.mephi.hbs.booking.exception.BusinessErrorType.USERNAME_ALREADY_EXISTS;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = PRIVATE, makeFinal = true)
public class CreateUserService {

    CreateUserRepository createUserRepository;
    LockUsernameRepository lockUsernameRepository;

    ToApiMapper<CreateUserSqlResponse, CreateUserApiResponse> createUserApiMapper;

    PasswordEncoder passwordEncoder;

    @Transactional
    public CreateUserApiResponse createUser(@Nonnull CreateUserApiRequest request) {
        String passwordHash = passwordEncoder.encode(request.password());

        lockUsernameRepository.lockUsername(request.username());

        CreateUserSqlResponse user = createUserRepository.createUser(CreateUserSqlRequest.builder()
                        .username(request.username())
                        .passwordHash(passwordHash)
                        .role(request.role().name())
                        .build()
                )
                .orElseThrow(() -> BusinessLogicException.of(USERNAME_ALREADY_EXISTS));

        return createUserApiMapper.toApi(user);
    }

}
