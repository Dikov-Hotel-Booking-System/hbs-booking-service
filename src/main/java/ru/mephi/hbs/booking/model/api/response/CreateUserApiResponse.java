package ru.mephi.hbs.booking.model.api.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;
import ru.mephi.hbs.booking.enums.UserRole;

@Builder
public record CreateUserApiResponse(

        @JsonProperty(value = "id", required = true)
        Long id,

        @JsonProperty(value = "username", required = true)
        String username,

        @JsonProperty(value = "role", required = true)
        UserRole role

) {}
