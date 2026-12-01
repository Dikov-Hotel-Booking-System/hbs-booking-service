package ru.mephi.hbs.booking.annotation;

import org.springframework.security.core.annotation.AuthenticationPrincipal;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Documented
@Target(ElementType.PARAMETER)
@Retention(RetentionPolicy.RUNTIME)
@AuthenticationPrincipal(expression = "attributes['" + UserId.ATTRIBUTE + "']", errorOnInvalidType = true)
public @interface UserId {

    String ATTRIBUTE = "userId";

}
