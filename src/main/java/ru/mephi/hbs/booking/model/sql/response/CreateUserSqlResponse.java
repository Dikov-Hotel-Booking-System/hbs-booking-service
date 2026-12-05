package ru.mephi.hbs.booking.model.sql.response;

import jakarta.annotation.Nonnull;
import lombok.Builder;

@Builder
public record CreateUserSqlResponse(

        @Nonnull
        Long id,

        @Nonnull
        String username,

        @Nonnull
        String role

) {}
