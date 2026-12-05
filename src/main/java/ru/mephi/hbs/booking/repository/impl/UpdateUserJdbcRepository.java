package ru.mephi.hbs.booking.repository.impl;

import jakarta.annotation.Nonnull;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;
import ru.mephi.hbs.booking.model.sql.request.CheckUsernameConflictSqlRequest;
import ru.mephi.hbs.booking.model.sql.request.UpdateUserSqlRequest;
import ru.mephi.hbs.booking.model.sql.response.UpdateUserSqlResponse;
import ru.mephi.hbs.booking.repository.UpdateUserRepository;

import java.util.Optional;

import static java.sql.Types.VARCHAR;
import static lombok.AccessLevel.PRIVATE;
import static ru.mephi.hbs.booking.enums.QueryPath.CHECK_UPDATE_USERNAME;
import static ru.mephi.hbs.booking.enums.QueryPath.UPDATE_USER;

@Repository
@RequiredArgsConstructor
@FieldDefaults(level = PRIVATE, makeFinal = true)
public class UpdateUserJdbcRepository implements UpdateUserRepository {

    JdbcClient jdbcClient;

    @Override
    public boolean hasUsernameConflict(@Nonnull CheckUsernameConflictSqlRequest request) {
        return jdbcClient.sql(CHECK_UPDATE_USERNAME.sql())
                .param("id", request.id())
                .param("username", request.username())
                .query(Boolean.class)
                .single();
    }

    @Override
    public Optional<UpdateUserSqlResponse> updateUser(@Nonnull UpdateUserSqlRequest request) {
        return jdbcClient.sql(UPDATE_USER.sql())
                .param("id", request.id())
                .param("username", request.username(), VARCHAR)
                .param("password_hash", request.passwordHash(), VARCHAR)
                .param("role", request.role(), VARCHAR)
                .query((rs, rowNum) -> UpdateUserSqlResponse.builder()
                        .id(rs.getLong("id"))
                        .username(rs.getString("username"))
                        .role(rs.getString("role"))
                        .build()
                )
                .optional();
    }

}
