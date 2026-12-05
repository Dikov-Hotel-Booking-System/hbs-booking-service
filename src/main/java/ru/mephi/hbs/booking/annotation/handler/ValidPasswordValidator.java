package ru.mephi.hbs.booking.annotation.handler;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import ru.mephi.hbs.booking.annotation.ValidPassword;

import static java.nio.charset.StandardCharsets.UTF_8;
import static ru.mephi.hbs.booking.annotation.ValidPassword.MAX_UTF8_BYTES;

public class ValidPasswordValidator implements ConstraintValidator<ValidPassword, String> {

    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {
        if (value == null) {
            return true;
        }

        return value.length() <= MAX_UTF8_BYTES
                && UTF_8.newEncoder().canEncode(value)
                && value.getBytes(UTF_8).length <= MAX_UTF8_BYTES;
    }

}
