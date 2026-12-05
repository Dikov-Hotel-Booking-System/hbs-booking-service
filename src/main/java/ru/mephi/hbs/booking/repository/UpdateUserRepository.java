package ru.mephi.hbs.booking.repository;

import jakarta.annotation.Nonnull;
import ru.mephi.hbs.booking.model.sql.request.UpdateUserSqlRequest;
import ru.mephi.hbs.booking.model.sql.response.UpdateUserSqlResponse;

import java.util.Optional;

public interface UpdateUserRepository {

    Optional<UpdateUserSqlResponse> updateUser(@Nonnull UpdateUserSqlRequest request);

}
