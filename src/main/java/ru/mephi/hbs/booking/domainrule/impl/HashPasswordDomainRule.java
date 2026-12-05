package ru.mephi.hbs.booking.domainrule.impl;

import jakarta.annotation.Nonnull;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.security.crypto.password.PasswordEncoder;
import ru.mephi.hbs.booking.annotation.DomainRule;

import static lombok.AccessLevel.PRIVATE;
import static ru.mephi.hbs.booking.config.DomainRuleConfig.HASH_PASSWORD_RULE;

@RequiredArgsConstructor
@DomainRule(HASH_PASSWORD_RULE)
@FieldDefaults(level = PRIVATE, makeFinal = true)
public class HashPasswordDomainRule implements ru.mephi.hbs.booking.domainrule.DomainRule<String, String> {

    PasswordEncoder passwordEncoder;

    @Override
    public String apply(@Nonnull String password) {
        return passwordEncoder.encode(password);
    }

}
