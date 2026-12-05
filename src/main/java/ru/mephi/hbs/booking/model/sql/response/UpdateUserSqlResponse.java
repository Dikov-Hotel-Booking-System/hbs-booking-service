package ru.mephi.hbs.booking.model.sql.response;

import jakarta.annotation.Nonnull;
import lombok.Builder;
import ru.mephi.hbs.booking.enums.UserRole;

@Builder
public record UpdateUserSqlResponse(

        long id,
        @Nonnull
        String username,
        @Nonnull
        UserRole role

) {}
