package ru.mephi.hbs.booking.annotation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import jakarta.validation.constraints.Pattern;

import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.Target;

import static java.lang.annotation.ElementType.FIELD;
import static java.lang.annotation.ElementType.RECORD_COMPONENT;
import static java.lang.annotation.RetentionPolicy.RUNTIME;

@Documented
@Target({FIELD, RECORD_COMPONENT})
@Retention(RUNTIME)
@Constraint(validatedBy = {})
@NotBlankIfPresent(message = "укажите логин")
@Pattern(regexp = "[^\\x00]*", message = "логин содержит недопустимый символ")
public @interface ValidUsername {

    String message() default "недопустимый логин";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};

}
