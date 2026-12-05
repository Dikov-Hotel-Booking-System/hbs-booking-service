package ru.mephi.hbs.booking.repository.impl;

import jakarta.annotation.Nonnull;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;
import ru.mephi.hbs.booking.model.sql.request.CreateUserSqlRequest;
import ru.mephi.hbs.booking.model.sql.response.CreateUserSqlResponse;
import ru.mephi.hbs.booking.repository.CreateUserRepository;
import ru.mephi.hbs.booking.repository.slice.LockUsernameRepositorySlice;

import java.util.Optional;

import static lombok.AccessLevel.PRIVATE;
import static ru.mephi.hbs.booking.enums.QueryPath.CREATE_USER;
import static ru.mephi.hbs.booking.enums.QueryPath.LOCK_USERNAME;

@Repository
@RequiredArgsConstructor
@FieldDefaults(level = PRIVATE, makeFinal = true)
public class CreateUserJdbcRepository implements CreateUserRepository,
        LockUsernameRepositorySlice {

    JdbcClient jdbcClient;

    @Override
    public void lockUsername(@Nonnull String username) {
        jdbcClient.sql(LOCK_USERNAME.sql())
                .param("username", username)
                .query(Integer.class)
                .single();
    }

    @Override
    public Optional<CreateUserSqlResponse> createUser(@Nonnull CreateUserSqlRequest request) {
        return jdbcClient.sql(CREATE_USER.sql())
                .param("username", request.username())
                .param("password_hash", request.passwordHash())
                .param("role", request.role())
                .query((rs, rowNum) -> CreateUserSqlResponse.builder()
                        .id(rs.getLong("id"))
                        .username(rs.getString("username"))
                        .role(rs.getString("role"))
                        .build()
                )
                .optional();
    }

}
