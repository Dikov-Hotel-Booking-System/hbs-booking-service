package ru.mephi.hbs.booking.exception;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.http.HttpStatus;

import static lombok.AccessLevel.PRIVATE;
import static org.springframework.http.HttpStatus.NOT_FOUND;

@Getter
@RequiredArgsConstructor
@FieldDefaults(level = PRIVATE, makeFinal = true)
public enum BusinessErrorType {

    BOOKING_NOT_FOUND(1002, NOT_FOUND, "бронирование не найдено"),
    ;

    int code;
    HttpStatus status;
    String message;

}
