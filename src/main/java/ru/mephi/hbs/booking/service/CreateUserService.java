package ru.mephi.hbs.booking.service;

import jakarta.annotation.Nonnull;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Service;
import ru.mephi.hbs.booking.annotation.DomainRuleQualifier;
import ru.mephi.hbs.booking.domainrule.DomainRule;
import ru.mephi.hbs.booking.exception.BusinessLogicException;
import ru.mephi.hbs.booking.mapper.ToApiMapper;
import ru.mephi.hbs.booking.model.api.request.CreateUserApiRequest;
import ru.mephi.hbs.booking.model.api.response.CreateUserApiResponse;
import ru.mephi.hbs.booking.model.sql.request.CreateUserSqlRequest;
import ru.mephi.hbs.booking.model.sql.response.CreateUserSqlResponse;
import ru.mephi.hbs.booking.repository.CreateUserRepository;

import static lombok.AccessLevel.PRIVATE;
import static ru.mephi.hbs.booking.config.DomainRuleConfig.HASH_PASSWORD_RULE;
import static ru.mephi.hbs.booking.exception.BusinessErrorType.USERNAME_ALREADY_EXISTS;

@Service
@FieldDefaults(level = PRIVATE, makeFinal = true)
public class CreateUserService {

    CreateUserRepository createUserRepository;

    ToApiMapper<CreateUserSqlResponse, CreateUserApiResponse> createUserApiMapper;

    DomainRule<String, String> hashPasswordRule;

    public CreateUserService(
            CreateUserRepository createUserRepository,
            ToApiMapper<CreateUserSqlResponse, CreateUserApiResponse> createUserApiMapper,
            @DomainRuleQualifier(HASH_PASSWORD_RULE) DomainRule<String, String> hashPasswordRule
    ) {
        this.createUserRepository = createUserRepository;
        this.createUserApiMapper = createUserApiMapper;
        this.hashPasswordRule = hashPasswordRule;
    }

    public CreateUserApiResponse createUser(@Nonnull CreateUserApiRequest request) {
        String passwordHash = hashPasswordRule.apply(request.password());

        CreateUserSqlResponse user = createUserRepository.createUser(CreateUserSqlRequest.builder()
                        .username(request.username())
                        .passwordHash(passwordHash)
                        .role(request.role())
                        .build()
                )
                .orElseThrow(() -> BusinessLogicException.of(USERNAME_ALREADY_EXISTS));

        return createUserApiMapper.toApi(user);
    }

}
