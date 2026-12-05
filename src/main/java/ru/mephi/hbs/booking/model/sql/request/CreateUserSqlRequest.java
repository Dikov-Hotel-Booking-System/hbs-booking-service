package ru.mephi.hbs.booking.model.sql.request;

import jakarta.annotation.Nonnull;
import lombok.Builder;

@Builder
public record CreateUserSqlRequest(

        @Nonnull
        String username,

        @Nonnull
        String passwordHash,

        @Nonnull
        String role

) {}
