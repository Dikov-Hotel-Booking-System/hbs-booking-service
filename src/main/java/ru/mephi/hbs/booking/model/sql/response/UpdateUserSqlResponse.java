package ru.mephi.hbs.booking.model.sql.response;

import jakarta.annotation.Nonnull;
import lombok.Builder;

@Builder
public record UpdateUserSqlResponse(

        long id,

        @Nonnull
        String username,

        @Nonnull
        String role

) {}
