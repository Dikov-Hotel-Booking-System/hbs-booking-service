package ru.mephi.hbs.booking.annotation.handler;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import org.jspecify.annotations.NonNull;
import ru.mephi.hbs.booking.annotation.Utf8MaxLength;

import static java.nio.charset.StandardCharsets.UTF_8;

public class Utf8MaxLengthValidator implements ConstraintValidator<Utf8MaxLength, String> {

    private int maxLength;

    @Override
    public void initialize(@NonNull Utf8MaxLength constraint) {
        maxLength = constraint.value();
    }

    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {
        if (value == null) {
            return true;
        }

        return value.length() <= maxLength
                && UTF_8.newEncoder().canEncode(value)
                && value.getBytes(UTF_8).length <= maxLength;
    }

}
