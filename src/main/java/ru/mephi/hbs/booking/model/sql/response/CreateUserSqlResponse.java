package ru.mephi.hbs.booking.model.sql.response;

import jakarta.annotation.Nonnull;
import lombok.Builder;
import ru.mephi.hbs.booking.enums.UserRole;

@Builder
public record CreateUserSqlResponse(

        @Nonnull
        Long id,

        @Nonnull
        String username,

        @Nonnull
        UserRole role

) {}
