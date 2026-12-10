package ru.mephi.hbs.booking.repository.impl;

import jakarta.annotation.Nonnull;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;
import ru.mephi.hbs.booking.repository.LockUsernameRepository;

import static lombok.AccessLevel.PRIVATE;
import static ru.mephi.hbs.booking.enums.QueryPath.LOCK_USERNAME;

@Repository
@RequiredArgsConstructor
@FieldDefaults(level = PRIVATE, makeFinal = true)
public class LockUsernameJdbcRepository implements LockUsernameRepository {

    JdbcClient jdbcClient;

    @Override
    public void lockUsername(@Nonnull String username) {
        jdbcClient.sql(LOCK_USERNAME.sql())
                .param("username", username)
                .query(Integer.class)
                .single();
    }

}
