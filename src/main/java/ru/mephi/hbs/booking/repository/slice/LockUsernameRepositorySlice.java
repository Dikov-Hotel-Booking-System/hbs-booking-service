package ru.mephi.hbs.booking.repository.slice;

import jakarta.annotation.Nonnull;

public interface LockUsernameRepositorySlice {

    void lockUsername(@Nonnull String username);

}
