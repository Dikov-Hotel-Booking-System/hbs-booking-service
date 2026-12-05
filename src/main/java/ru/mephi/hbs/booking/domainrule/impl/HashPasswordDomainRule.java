package ru.mephi.hbs.booking.domainrule.impl;

import jakarta.annotation.Nonnull;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.security.crypto.password.PasswordEncoder;
import ru.mephi.hbs.booking.domainrule.DomainRule;

import static lombok.AccessLevel.PRIVATE;

@RequiredArgsConstructor
@FieldDefaults(level = PRIVATE, makeFinal = true)
public class HashPasswordDomainRule implements DomainRule<String, String> {

    PasswordEncoder passwordEncoder;

    @Override
    public String apply(@Nonnull String password) {
        return passwordEncoder.encode(password);
    }

}
