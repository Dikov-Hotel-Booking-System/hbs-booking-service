package ru.mephi.hbs.booking.model.api.request;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.Builder;
import ru.mephi.hbs.booking.annotation.Utf8MaxLength;
import ru.mephi.hbs.booking.enums.UserRole;

import static com.fasterxml.jackson.annotation.JsonProperty.Access.WRITE_ONLY;

@Builder
public record UpdateUserApiRequest(

        @Positive(message = "идентификатор пользователя должен быть положительным")
        @NotNull(message = "укажите идентификатор пользователя")
        Long id,

        @Pattern(regexp = "(?s).*\\P{javaWhitespace}.*", message = "укажите логин")
        @Pattern(regexp = "[^\\x00]*", message = "логин содержит недопустимый символ")
        @Size(max = 100, message = "логин не может быть длиннее {max} символов")
        String username,

        @Utf8MaxLength(72)
        @JsonProperty(access = WRITE_ONLY)
        @Pattern(regexp = "(?s).*\\P{javaWhitespace}.*", message = "укажите пароль")
        @Size(min = 6, message = "пароль должен содержать не менее {min} символов")
        String password,

        UserRole role

) {

    @JsonIgnore
    @AssertTrue(message = "укажите логин, пароль или роль для обновления")
    public boolean isChangeProvided() {
        return username != null || password != null || role != null;
    }

    @Override
    public String toString() {
        return "UpdateUserApiRequest[id=" + id + ", role=" + role + "]";
    }

}
