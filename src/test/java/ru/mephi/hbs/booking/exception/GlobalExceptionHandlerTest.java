package ru.mephi.hbs.booking.exception;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.http.ResponseEntity;
import ru.mephi.hbs.booking.model.api.response.ErrorApiResponse;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.springframework.http.HttpStatus.INTERNAL_SERVER_ERROR;

class GlobalExceptionHandlerTest {

    private final GlobalExceptionHandler handler = new GlobalExceptionHandler();

    @Test
    @DisplayName("Внутренняя ошибка возвращает общий код и сообщение")
    void handleException_shouldReturnPublicError() {
        ResponseEntity<ErrorApiResponse> response = handler.handleException(new IllegalStateException("details"));

        assertEquals(INTERNAL_SERVER_ERROR, response.getStatusCode());
        assertEquals(9999, response.getBody().errorCode());
        assertEquals("внутренняя ошибка сервера", response.getBody().message());
    }

}
