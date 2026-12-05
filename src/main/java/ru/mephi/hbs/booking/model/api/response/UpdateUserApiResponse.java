package ru.mephi.hbs.booking.model.api.response;

import jakarta.annotation.Nonnull;
import lombok.Builder;
import ru.mephi.hbs.booking.enums.UserRole;

@Builder
public record UpdateUserApiResponse(

        long id,
        @Nonnull
        String username,
        @Nonnull
        UserRole role

) {}
