package ru.mephi.hbs.booking.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;
import ru.mephi.hbs.booking.annotation.DomainRuleQualifier;
import ru.mephi.hbs.booking.domainrule.DomainRule;
import ru.mephi.hbs.booking.domainrule.impl.HashPasswordDomainRule;

@Configuration
public class DomainRuleConfig {

    public static final String HASH_PASSWORD_RULE = "hashPasswordRule";

    @Bean(HASH_PASSWORD_RULE)
    @DomainRuleQualifier(HASH_PASSWORD_RULE)
    DomainRule<String, String> hashPasswordRule(PasswordEncoder passwordEncoder) {
        return new HashPasswordDomainRule(passwordEncoder);
    }

}
