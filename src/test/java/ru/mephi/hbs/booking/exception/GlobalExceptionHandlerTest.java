package ru.mephi.hbs.booking.exception;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.http.ResponseEntity;
import ru.mephi.hbs.booking.model.api.response.ErrorApiResponse;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.springframework.http.HttpStatus.INTERNAL_SERVER_ERROR;
import static org.springframework.http.HttpStatus.NOT_FOUND;
import static ru.mephi.hbs.booking.exception.BusinessErrorType.BOOKING_NOT_FOUND;

class GlobalExceptionHandlerTest {

    private final GlobalExceptionHandler handler = new GlobalExceptionHandler();

    @Test
    @DisplayName("Бизнес-ошибка возвращает код и сообщение о недоступной брони")
    void handleBusinessLogicException_shouldReturnBookingNotFound() {
        BusinessLogicException exception = BusinessLogicException.of(BOOKING_NOT_FOUND);

        ResponseEntity<ErrorApiResponse> response = handler.handleBusinessLogicException(exception);

        assertEquals(NOT_FOUND, response.getStatusCode());
        assertEquals(1002, response.getBody().errorCode());
        assertEquals("бронирование не найдено", response.getBody().message());
    }

    @Test
    @DisplayName("Внутренняя ошибка возвращает общий код и сообщение")
    void handleException_shouldReturnPublicError() {
        ResponseEntity<ErrorApiResponse> response = handler.handleException(new IllegalStateException("details"));

        assertEquals(INTERNAL_SERVER_ERROR, response.getStatusCode());
        assertEquals(9999, response.getBody().errorCode());
        assertEquals("внутренняя ошибка сервера", response.getBody().message());
    }

}
