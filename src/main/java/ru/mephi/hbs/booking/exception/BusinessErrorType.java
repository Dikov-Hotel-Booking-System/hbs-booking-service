package ru.mephi.hbs.booking.exception;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.http.HttpStatus;

import static lombok.AccessLevel.PRIVATE;
import static org.springframework.http.HttpStatus.BAD_REQUEST;
import static org.springframework.http.HttpStatus.CONFLICT;
import static org.springframework.http.HttpStatus.NOT_FOUND;

@Getter
@RequiredArgsConstructor
@FieldDefaults(level = PRIVATE, makeFinal = true)
public enum BusinessErrorType {

    BOOKING_NOT_FOUND(1002, NOT_FOUND, "бронирование не найдено"),
    USERNAME_ALREADY_EXISTS(1005, CONFLICT, "пользователь с таким логином уже существует"),
    USER_NOT_FOUND(1006, NOT_FOUND, "пользователь не найден"),
    USER_HAS_BOOKINGS(1007, CONFLICT, "нельзя удалить пользователя с бронированиями"),
    USER_UPDATE_FIELDS_REQUIRED(1008, BAD_REQUEST, "укажите логин, пароль или роль для обновления"),
    ;

    int code;
    HttpStatus status;
    String message;

}
