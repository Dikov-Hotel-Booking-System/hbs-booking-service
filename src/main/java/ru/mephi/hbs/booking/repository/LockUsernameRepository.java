package ru.mephi.hbs.booking.repository;

import jakarta.annotation.Nonnull;

public interface LockUsernameRepository {

    void lockUsername(@Nonnull String username);

}
