package ru.mephi.hbs.booking.annotation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.Target;

import static java.lang.annotation.ElementType.FIELD;
import static java.lang.annotation.ElementType.RECORD_COMPONENT;
import static java.lang.annotation.RetentionPolicy.RUNTIME;

@Documented
@Utf8MaxLength(72)
@Target({FIELD, RECORD_COMPONENT})
@Retention(RUNTIME)
@Constraint(validatedBy = {})
@NotBlankIfPresent(message = "укажите пароль")
public @interface ValidPassword {

    String message() default "недопустимый пароль";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};

}
