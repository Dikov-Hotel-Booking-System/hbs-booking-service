package ru.mephi.hbs.booking.mapper;

import jakarta.annotation.Nonnull;

public interface ToApiMapper<S, T> {

    T toApi(@Nonnull S source);

}
