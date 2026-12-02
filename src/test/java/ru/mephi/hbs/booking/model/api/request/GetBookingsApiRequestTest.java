package ru.mephi.hbs.booking.model.api.request;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class GetBookingsApiRequestTest {

    private static final ValidatorFactory VALIDATOR_FACTORY = Validation.buildDefaultValidatorFactory();
    private static final Validator VALIDATOR = VALIDATOR_FACTORY.getValidator();

    @AfterAll
    static void closeValidatorFactory() {
        VALIDATOR_FACTORY.close();
    }

    @Test
    @DisplayName("Параметры страницы можно опустить")
    void missingParams_shouldPassValidation() {
        Set<ConstraintViolation<GetBookingsApiRequest>> violations = VALIDATOR.validate(
                new GetBookingsApiRequest(null, null)
        );

        assertTrue(violations.isEmpty());
    }

    @ParameterizedTest
    @CsvSource({"0, 1", "0, 100"})
    @DisplayName("Допустимые границы размера страницы проходят валидацию")
    void validPage_shouldPassValidation(int page, int size) {
        Set<ConstraintViolation<GetBookingsApiRequest>> violations = VALIDATOR.validate(buildRequest(page, size));

        assertTrue(violations.isEmpty());
    }

    @ParameterizedTest
    @CsvSource({"-1, 20, page", "0, 0, size", "0, 101, size"})
    @DisplayName("Недопустимые параметры страницы дают ошибку в ожидаемом поле")
    void invalidPage_shouldFailValidation(int page, int size, String expectedField) {
        Set<ConstraintViolation<GetBookingsApiRequest>> violations = VALIDATOR.validate(buildRequest(page, size));

        assertEquals(1, violations.size());
        assertEquals(expectedField, violations.iterator().next().getPropertyPath().toString());
    }

    private static GetBookingsApiRequest buildRequest(int page, int size) {
        return GetBookingsApiRequest.builder()
                .page(page)
                .size(size)
                .build();
    }

}
