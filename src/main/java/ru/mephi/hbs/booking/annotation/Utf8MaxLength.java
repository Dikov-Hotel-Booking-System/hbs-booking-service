package ru.mephi.hbs.booking.annotation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import ru.mephi.hbs.booking.annotation.handler.Utf8MaxLengthValidator;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Documented
@Target({
        ElementType.FIELD,
        ElementType.PARAMETER,
        ElementType.RECORD_COMPONENT,
        ElementType.ANNOTATION_TYPE
})
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = Utf8MaxLengthValidator.class)
public @interface Utf8MaxLength {

    int value();
    String message() default "значение должно корректно кодироваться в UTF-8 и занимать не более {value} байт";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};

}
