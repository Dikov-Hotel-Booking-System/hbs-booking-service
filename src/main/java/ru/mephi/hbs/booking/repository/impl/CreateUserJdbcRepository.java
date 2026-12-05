package ru.mephi.hbs.booking.repository.impl;

import jakarta.annotation.Nonnull;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;
import ru.mephi.hbs.booking.enums.UserRole;
import ru.mephi.hbs.booking.model.sql.request.CreateUserSqlRequest;
import ru.mephi.hbs.booking.model.sql.response.CreateUserSqlResponse;
import ru.mephi.hbs.booking.repository.CreateUserRepository;

import java.util.Optional;

import static lombok.AccessLevel.PRIVATE;
import static ru.mephi.hbs.booking.enums.QueryPath.CREATE_USER;

@Repository
@RequiredArgsConstructor
@FieldDefaults(level = PRIVATE, makeFinal = true)
public class CreateUserJdbcRepository implements CreateUserRepository {

    JdbcClient jdbcClient;

    @Override
    public Optional<CreateUserSqlResponse> createUser(@Nonnull CreateUserSqlRequest request) {
        return jdbcClient.sql(CREATE_USER.sql())
                .param("username", request.username())
                .param("password_hash", request.passwordHash())
                .param("role", request.role().name())
                .query((rs, rowNum) -> CreateUserSqlResponse.builder()
                        .id(rs.getLong("id"))
                        .username(rs.getString("username"))
                        .role(UserRole.valueOf(rs.getString("role")))
                        .build()
                )
                .optional();
    }

}
