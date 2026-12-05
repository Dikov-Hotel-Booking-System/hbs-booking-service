package ru.mephi.hbs.booking.config;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import ru.mephi.hbs.booking.domainrule.DomainRule;
import ru.mephi.hbs.booking.domainrule.impl.HashPasswordDomainRule;

import static org.junit.jupiter.api.Assertions.assertSame;
import static ru.mephi.hbs.booking.config.DomainRuleConfig.HASH_PASSWORD_RULE;

class DomainRuleConfigTest {

    @Test
    @DisplayName("Именованное правило выбирается среди бинов с одинаковыми типами")
    void configuration_shouldSelectNamedRule() {
        try (AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(
                TestRules.class, RuleConsumer.class
        )) {
            RuleConsumer consumer = context.getBean(RuleConsumer.class);

            assertSame(context.getBean(HASH_PASSWORD_RULE), consumer.selectedRule());
        }
    }

    @Configuration(proxyBeanMethods = false)
    @ComponentScan(basePackageClasses = HashPasswordDomainRule.class)
    static class TestRules {

        @Bean
        PasswordEncoder passwordEncoder() {
            return new BCryptPasswordEncoder();
        }

        @Bean
        DomainRule<String, String> anotherRule() {
            return value -> value;
        }

    }

    record RuleConsumer(@Qualifier(HASH_PASSWORD_RULE) DomainRule<String, String> selectedRule) {}

}
