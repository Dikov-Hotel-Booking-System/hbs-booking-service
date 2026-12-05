package ru.mephi.hbs.booking.model.api.request;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Builder;
import ru.mephi.hbs.booking.annotation.Utf8MaxLength;
import ru.mephi.hbs.booking.enums.UserRole;

import static com.fasterxml.jackson.annotation.JsonProperty.Access.WRITE_ONLY;

@Builder
public record CreateUserApiRequest(

        @NotBlank(message = "укажите логин")
        @Pattern(regexp = "[^\\x00]*", message = "логин содержит недопустимый символ")
        @Size(max = 100, message = "логин не может быть длиннее {max} символов")
        String username,

        @Utf8MaxLength(72)
        @NotBlank(message = "укажите пароль")
        @JsonProperty(access = WRITE_ONLY)
        @Size(min = 6, message = "пароль должен содержать не менее {min} символов")
        String password,

        @NotNull(message = "укажите роль")
        UserRole role

) {

    @Override
    public String toString() {
        return "CreateUserApiRequest[role=" + role + "]";
    }

}
