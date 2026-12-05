package ru.mephi.hbs.booking.model.sql.request;

import jakarta.annotation.Nonnull;
import lombok.Builder;

@Builder
public record CheckUsernameConflictSqlRequest(

        long id,

        @Nonnull
        String username

) {}
