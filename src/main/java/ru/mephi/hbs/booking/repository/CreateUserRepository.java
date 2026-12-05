package ru.mephi.hbs.booking.repository;

import jakarta.annotation.Nonnull;
import ru.mephi.hbs.booking.model.sql.request.CreateUserSqlRequest;
import ru.mephi.hbs.booking.model.sql.response.CreateUserSqlResponse;

import java.util.Optional;

public interface CreateUserRepository {

    void lockUsername(@Nonnull String username);

    Optional<CreateUserSqlResponse> createUser(@Nonnull CreateUserSqlRequest request);

}
