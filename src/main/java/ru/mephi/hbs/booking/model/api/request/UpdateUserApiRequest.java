package ru.mephi.hbs.booking.model.api.request;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.Builder;
import ru.mephi.hbs.booking.annotation.UserChangeProvided;
import ru.mephi.hbs.booking.annotation.ValidPassword;
import ru.mephi.hbs.booking.annotation.ValidUsername;
import ru.mephi.hbs.booking.enums.UserRole;

import static com.fasterxml.jackson.annotation.JsonProperty.Access.WRITE_ONLY;

@Builder
@UserChangeProvided
public record UpdateUserApiRequest(

        @Positive(message = "идентификатор пользователя должен быть положительным")
        @NotNull(message = "укажите идентификатор пользователя")
        Long id,

        @ValidUsername
        @Size(max = 100, message = "логин не может быть длиннее {max} символов")
        String username,

        @ValidPassword
        @JsonProperty(access = WRITE_ONLY)
        @Size(min = 6, message = "пароль должен содержать не менее {min} символов")
        String password,

        UserRole role

) {}
