package ru.mephi.hbs.booking.model.api.request;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import org.jspecify.annotations.NonNull;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.ValueSource;
import ru.mephi.hbs.booking.enums.UserRole;

import java.util.Set;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static ru.mephi.hbs.booking.enums.UserRole.USER;

class CreateUserApiRequestTest {

    private static final String USERNAME = "username";
    private static final String PASSWORD = "password";
    private static final String BLANK = " ";
    private static final int MIN_PASSWORD_LENGTH = 6;
    private static final int MAX_PASSWORD_BYTES = 72;
    private static final int MAX_USERNAME_LENGTH = 100;

    private static final ValidatorFactory VALIDATOR_FACTORY = Validation.buildDefaultValidatorFactory();
    private static final Validator VALIDATOR = VALIDATOR_FACTORY.getValidator();

    @AfterAll
    static void closeValidatorFactory() {
        VALIDATOR_FACTORY.close();
    }

    @ParameterizedTest
    @ValueSource(ints = {MIN_PASSWORD_LENGTH, MAX_PASSWORD_BYTES})
    @DisplayName("Логин и пароль допустимой длины проходят валидацию")
    void validFields_shouldPassValidation(int passwordLength) {
        CreateUserApiRequest request = buildRequest("u".repeat(MAX_USERNAME_LENGTH), "p".repeat(passwordLength), USER);

        assertTrue(VALIDATOR.validate(request).isEmpty());
    }

    @Test
    @DisplayName("Пароль с многобайтовыми символами проходит валидацию на границе 72 байт")
    void utf8PasswordAtByteLimit_shouldPassValidation() {
        CreateUserApiRequest request = buildRequest(USERNAME, "я".repeat(MAX_PASSWORD_BYTES / 2), USER);

        assertTrue(VALIDATOR.validate(request).isEmpty());
    }

    @ParameterizedTest
    @MethodSource("invalidRequests")
    @DisplayName("Некорректный запрос даёт ошибку в ожидаемом поле")
    void invalidRequest_shouldRejectField(CreateUserApiRequest request, String expectedField) {
        Set<ConstraintViolation<CreateUserApiRequest>> violations = VALIDATOR.validate(request);

        assertFalse(violations.isEmpty());
        for (ConstraintViolation<CreateUserApiRequest> violation : violations) {
            assertEquals(expectedField, violation.getPropertyPath().toString());
        }
    }

    @Test
    @DisplayName("Строковое представление запроса скрывает пароль")
    void toString_shouldOmitPassword() {
        CreateUserApiRequest request = buildRequest(USERNAME, PASSWORD, USER);

        assertFalse(request.toString().contains(PASSWORD));
    }

    private static @NonNull Stream<Arguments> invalidRequests() {
        return Stream.of(
                Arguments.of(buildRequest(null, PASSWORD, USER), USERNAME),
                Arguments.of(buildRequest(BLANK, PASSWORD, USER), USERNAME),
                Arguments.of(buildRequest("u".repeat(MAX_USERNAME_LENGTH + 1), PASSWORD, USER), USERNAME),
                Arguments.of(buildRequest("u" + (char) 0, PASSWORD, USER), USERNAME),
                Arguments.of(buildRequest(USERNAME, null, USER), PASSWORD),
                Arguments.of(buildRequest(USERNAME, BLANK.repeat(MIN_PASSWORD_LENGTH), USER), PASSWORD),
                Arguments.of(buildRequest(USERNAME, "p".repeat(MIN_PASSWORD_LENGTH - 1), USER), PASSWORD),
                Arguments.of(buildRequest(USERNAME, "p".repeat(MAX_PASSWORD_BYTES + 1), USER), PASSWORD),
                Arguments.of(buildRequest(USERNAME, "я".repeat(MAX_PASSWORD_BYTES / 2 + 1), USER), PASSWORD),
                Arguments.of(buildRequest(USERNAME, PASSWORD, null), "role")
        );
    }

    private static CreateUserApiRequest buildRequest(String username, String password, UserRole role) {
        return CreateUserApiRequest.builder()
                .username(username)
                .password(password)
                .role(role)
                .build();
    }

}
