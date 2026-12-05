package ru.mephi.hbs.booking.mapper.impl;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import ru.mephi.hbs.booking.model.api.response.UpdateUserApiResponse;
import ru.mephi.hbs.booking.model.sql.response.UpdateUserSqlResponse;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static ru.mephi.hbs.booking.enums.UserRole.ADMIN;

class UpdateUserApiMapperTest {

    private static final long USER_ID = 1L;
    private static final String USERNAME = "username";

    private final UpdateUserApiMapper updateUserApiMapper = new UpdateUserApiMapper();

    @Test
    @DisplayName("Маппер переносит идентификатор, логин и роль в ответ")
    void toApi_shouldMapUpdatedUser() {
        UpdateUserSqlResponse source = UpdateUserSqlResponse.builder()
                .id(USER_ID)
                .username(USERNAME)
                .role(ADMIN.name())
                .build();
        UpdateUserApiResponse expected = UpdateUserApiResponse.builder()
                .id(USER_ID)
                .username(USERNAME)
                .role(ADMIN)
                .build();

        assertEquals(expected, updateUserApiMapper.toApi(source));
    }

}
