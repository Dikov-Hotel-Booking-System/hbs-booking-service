package ru.mephi.hbs.booking.model.api.request;

import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.Set;
import java.util.stream.Stream;

import static java.util.stream.Collectors.toSet;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static ru.mephi.hbs.booking.enums.UserRole.ADMIN;

class UpdateUserApiRequestTest {

    private static final long USER_ID = 1L;
    private static final String USERNAME = "username";
    private static final String PASSWORD = "password";
    private static final ValidatorFactory FACTORY = Validation.buildDefaultValidatorFactory();
    private static final Validator VALIDATOR = FACTORY.getValidator();

    @AfterAll
    static void closeFactory() {
        FACTORY.close();
    }

    @ParameterizedTest
    @MethodSource("validRequests")
    @DisplayName("Запрос допускает изменение каждого поля отдельно")
    void validation_shouldAcceptPartialUpdate(UpdateUserApiRequest request) {
        assertTrue(VALIDATOR.validate(request).isEmpty());
    }

    @ParameterizedTest
    @MethodSource("invalidRequests")
    @DisplayName("Запрос требует идентификатор и не менее одного допустимого изменения")
    void validation_shouldRejectInvalidRequest(UpdateUserApiRequest request, String field) {
        Set<String> invalidFields = VALIDATOR.validate(request).stream()
                .map(violation -> violation.getPropertyPath().toString())
                .collect(toSet());

        assertEquals(Set.of(field), invalidFields);
    }

    @Test
    @DisplayName("Строковое представление скрывает логин и пароль")
    void toString_shouldHideCredentials() {
        UpdateUserApiRequest request = request().username(USERNAME).password(PASSWORD).build();

        assertFalse(request.toString().contains(USERNAME));
        assertFalse(request.toString().contains(PASSWORD));
    }

    private static Stream<UpdateUserApiRequest> validRequests() {
        return Stream.of(
                request().username(USERNAME).build(),
                request().password("я".repeat(36)).build(),
                request().role(ADMIN).build()
        );
    }

    private static Stream<Arguments> invalidRequests() {
        return Stream.of(
                Arguments.of(request().id(null).role(ADMIN).build(), "id"),
                Arguments.of(request().id(0L).role(ADMIN).build(), "id"),
                Arguments.of(request().build(), "changeProvided"),
                Arguments.of(request().username(" \u2003 ").build(), "username"),
                Arguments.of(request().username(USERNAME + '\0').build(), "username"),
                Arguments.of(request().username("a".repeat(101)).build(), "username"),
                Arguments.of(request().password(" ").build(), "password"),
                Arguments.of(request().password("я".repeat(37)).build(), "password")
        );
    }

    private static UpdateUserApiRequest.UpdateUserApiRequestBuilder request() {
        return UpdateUserApiRequest.builder().id(USER_ID);
    }

}
