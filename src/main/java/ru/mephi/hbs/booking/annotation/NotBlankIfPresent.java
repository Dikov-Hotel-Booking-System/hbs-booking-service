package ru.mephi.hbs.booking.annotation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import ru.mephi.hbs.booking.annotation.handler.NotBlankIfPresentValidator;

import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.Target;

import static java.lang.annotation.ElementType.ANNOTATION_TYPE;
import static java.lang.annotation.ElementType.FIELD;
import static java.lang.annotation.ElementType.RECORD_COMPONENT;
import static java.lang.annotation.RetentionPolicy.RUNTIME;

@Documented
@Target({FIELD, RECORD_COMPONENT, ANNOTATION_TYPE})
@Retention(RUNTIME)
@Constraint(validatedBy = NotBlankIfPresentValidator.class)
public @interface NotBlankIfPresent {

    String message() default "значение должно содержать непробельный символ";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};

}
