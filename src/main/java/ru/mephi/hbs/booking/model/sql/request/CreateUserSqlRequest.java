package ru.mephi.hbs.booking.model.sql.request;

import jakarta.annotation.Nonnull;
import lombok.Builder;
import ru.mephi.hbs.booking.enums.UserRole;

@Builder
public record CreateUserSqlRequest(

        @Nonnull
        String username,

        @Nonnull
        String passwordHash,

        @Nonnull
        UserRole role

) {

    @Override
    public String toString() {
        return "CreateUserSqlRequest[role=" + role + "]";
    }

}
