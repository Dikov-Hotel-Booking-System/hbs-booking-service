package ru.mephi.hbs.booking.annotation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import ru.mephi.hbs.booking.annotation.handler.ValidPasswordValidator;

import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.Target;

import static java.lang.annotation.ElementType.FIELD;
import static java.lang.annotation.ElementType.RECORD_COMPONENT;
import static java.lang.annotation.RetentionPolicy.RUNTIME;

@Documented
@Target({FIELD, RECORD_COMPONENT})
@Retention(RUNTIME)
@NotBlankIfPresent(message = "укажите пароль")
@Constraint(validatedBy = ValidPasswordValidator.class)
public @interface ValidPassword {

    int MAX_UTF8_BYTES = 72;

    String message() default "значение должно корректно кодироваться в UTF-8 и занимать не более "
            + MAX_UTF8_BYTES + " байт";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};

}
