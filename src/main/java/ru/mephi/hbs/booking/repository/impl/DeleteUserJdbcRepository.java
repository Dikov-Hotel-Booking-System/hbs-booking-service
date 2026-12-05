package ru.mephi.hbs.booking.repository.impl;

import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;
import ru.mephi.hbs.booking.repository.DeleteUserRepository;

import static lombok.AccessLevel.PRIVATE;
import static ru.mephi.hbs.booking.enums.QueryPath.DELETE_USER;
import static ru.mephi.hbs.booking.enums.QueryPath.LOCK_USER_FOR_DELETE;

@Repository
@RequiredArgsConstructor
@FieldDefaults(level = PRIVATE, makeFinal = true)
public class DeleteUserJdbcRepository implements DeleteUserRepository {

    JdbcClient jdbcClient;

    @Override
    public boolean lockUser(long id) {
        return jdbcClient.sql(LOCK_USER_FOR_DELETE.sql())
                .param("id", id)
                .query(Long.class)
                .optional()
                .isPresent();
    }

    @Override
    public boolean deleteUser(long id) {
        return jdbcClient.sql(DELETE_USER.sql())
                .param("id", id)
                .update() > 0;
    }

}
