package ru.mephi.hbs.booking.mapper.impl;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import ru.mephi.hbs.booking.model.api.response.CreateUserApiResponse;
import ru.mephi.hbs.booking.model.sql.response.CreateUserSqlResponse;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static ru.mephi.hbs.booking.enums.UserRole.ADMIN;

class CreateUserApiMapperTest {

    private static final long USER_ID = 1L;
    private static final String USERNAME = "username";

    private final CreateUserApiMapper mapper = new CreateUserApiMapper();

    @Test
    @DisplayName("Маппер переносит идентификатор, логин и роль в ответ")
    void toApi_shouldMapPublicUserFields() {
        CreateUserSqlResponse source = CreateUserSqlResponse.builder()
                .id(USER_ID)
                .username(USERNAME)
                .role(ADMIN.name())
                .build();

        CreateUserApiResponse response = mapper.toApi(source);

        assertEquals(USER_ID, response.id());
        assertEquals(USERNAME, response.username());
        assertEquals(ADMIN, response.role());
    }

}
