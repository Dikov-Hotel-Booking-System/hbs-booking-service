package ru.mephi.hbs.booking.annotation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import ru.mephi.hbs.booking.annotation.handler.UserChangeProvidedValidator;

import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.Target;

import static java.lang.annotation.ElementType.TYPE;
import static java.lang.annotation.RetentionPolicy.RUNTIME;

@Documented
@Target(TYPE)
@Retention(RUNTIME)
@Constraint(validatedBy = UserChangeProvidedValidator.class)
public @interface UserChangeProvided {

    String message() default "укажите логин, пароль или роль для обновления";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};

}
