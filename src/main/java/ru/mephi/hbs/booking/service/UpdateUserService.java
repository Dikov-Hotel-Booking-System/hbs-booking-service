package ru.mephi.hbs.booking.service;

import jakarta.annotation.Nonnull;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.mephi.hbs.booking.exception.BusinessLogicException;
import ru.mephi.hbs.booking.mapper.ToApiMapper;
import ru.mephi.hbs.booking.model.api.request.UpdateUserApiRequest;
import ru.mephi.hbs.booking.model.api.response.UpdateUserApiResponse;
import ru.mephi.hbs.booking.model.sql.request.UpdateUserSqlRequest;
import ru.mephi.hbs.booking.model.sql.response.UpdateUserSqlResponse;
import ru.mephi.hbs.booking.repository.UpdateUserRepository;

import static lombok.AccessLevel.PRIVATE;
import static ru.mephi.hbs.booking.exception.BusinessErrorType.USERNAME_ALREADY_EXISTS;
import static ru.mephi.hbs.booking.exception.BusinessErrorType.USER_NOT_FOUND;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = PRIVATE, makeFinal = true)
public class UpdateUserService {

    UpdateUserRepository updateUserRepository;

    ToApiMapper<UpdateUserSqlResponse, UpdateUserApiResponse> updateUserApiMapper;

    PasswordEncoder passwordEncoder;

    @Transactional
    public UpdateUserApiResponse updateUser(@Nonnull UpdateUserApiRequest request) {
        String password = request.password();
        String passwordHash = password == null ? null : passwordEncoder.encode(password);

        UpdateUserSqlResponse user;
        try {
            user = updateUserRepository.updateUser(UpdateUserSqlRequest.builder()
                            .id(request.id())
                            .username(request.username())
                            .passwordHash(passwordHash)
                            .role(request.role())
                            .build()
                    )
                    .orElseThrow(() -> BusinessLogicException.of(USER_NOT_FOUND));
        } catch (DuplicateKeyException exception) {
            throw BusinessLogicException.of(USERNAME_ALREADY_EXISTS);
        }

        return updateUserApiMapper.toApi(user);
    }

}
