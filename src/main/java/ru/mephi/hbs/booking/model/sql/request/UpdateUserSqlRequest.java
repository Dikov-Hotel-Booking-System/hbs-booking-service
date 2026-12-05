package ru.mephi.hbs.booking.model.sql.request;

import jakarta.annotation.Nullable;
import lombok.Builder;

@Builder
public record UpdateUserSqlRequest(

        long id,

        @Nullable
        String username,

        @Nullable
        String passwordHash,

        @Nullable
        String role

) {}
