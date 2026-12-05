package ru.mephi.hbs.booking.domainrule;

@FunctionalInterface
public interface DomainRule<Input, Output> {

    Output apply(Input input);

}
