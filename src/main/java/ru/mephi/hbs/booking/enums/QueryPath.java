package ru.mephi.hbs.booking.enums;

import org.springframework.core.io.ClassPathResource;

import java.io.IOException;

import static java.nio.charset.StandardCharsets.UTF_8;

public enum QueryPath {

    GET_BOOKINGS("queries/get_bookings/get_bookings.sql"),
    COUNT_BOOKINGS("queries/get_bookings/count_bookings.sql"),
    GET_BOOKING("queries/get_booking/get_booking.sql"),
    LOCK_USERNAME("queries/lock_username/lock_username.sql"),
    CREATE_USER("queries/create_user/create_user.sql"),
    CHECK_UPDATE_USERNAME("queries/update_user/check_username.sql"),
    UPDATE_USER("queries/update_user/update_user.sql"),
    LOCK_USER_FOR_DELETE("queries/delete_user/lock_user.sql"),
    DELETE_USER("queries/delete_user/delete_user.sql"),
    ;

    private final String sql;

    QueryPath(String path) {
        try {
            sql = new ClassPathResource(path).getContentAsString(UTF_8);
        } catch (IOException exception) {
            throw new IllegalStateException("Could not read SQL file " + path, exception);
        }
    }

    public String sql() {
        return sql;
    }

}
