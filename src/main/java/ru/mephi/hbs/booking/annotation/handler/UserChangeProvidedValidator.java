package ru.mephi.hbs.booking.annotation.handler;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import ru.mephi.hbs.booking.annotation.UserChangeProvided;
import ru.mephi.hbs.booking.model.api.request.UpdateUserApiRequest;

public class UserChangeProvidedValidator implements ConstraintValidator<UserChangeProvided, UpdateUserApiRequest> {

    @Override
    public boolean isValid(UpdateUserApiRequest request, ConstraintValidatorContext context) {
        boolean hasChanges = request.username() != null || request.password() != null || request.role() != null;
        if (!hasChanges) {
            context.disableDefaultConstraintViolation();
            context.buildConstraintViolationWithTemplate(context.getDefaultConstraintMessageTemplate())
                    .addPropertyNode("changeProvided")
                    .addConstraintViolation();
        }

        return hasChanges;
    }

}
