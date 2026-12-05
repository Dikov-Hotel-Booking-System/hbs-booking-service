package ru.mephi.hbs.booking.model.sql.request;

import jakarta.annotation.Nullable;
import lombok.Builder;
import ru.mephi.hbs.booking.enums.UserRole;

@Builder
public record UpdateUserSqlRequest(

        long id,
        @Nullable
        String username,
        @Nullable
        String passwordHash,
        @Nullable
        UserRole role

) {

    @Override
    public String toString() {
        return "UpdateUserSqlRequest[id=" + id + ", role=" + role + "]";
    }

}
