package ru.mephi.hbs.booking.enums;

import com.fasterxml.jackson.annotation.JsonCreator;

public enum UserRole {

    USER,
    ADMIN,
    ;

    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static UserRole fromJson(String role) {
        return valueOf(role);
    }

}
