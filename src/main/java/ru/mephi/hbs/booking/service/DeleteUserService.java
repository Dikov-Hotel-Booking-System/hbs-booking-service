package ru.mephi.hbs.booking.service;

import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.mephi.hbs.booking.exception.BusinessLogicException;
import ru.mephi.hbs.booking.repository.DeleteUserRepository;

import static lombok.AccessLevel.PRIVATE;
import static org.springframework.transaction.annotation.Isolation.READ_COMMITTED;
import static ru.mephi.hbs.booking.exception.BusinessErrorType.USER_HAS_BOOKINGS;
import static ru.mephi.hbs.booking.exception.BusinessErrorType.USER_NOT_FOUND;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = PRIVATE, makeFinal = true)
public class DeleteUserService {

    DeleteUserRepository deleteUserRepository;

    @Transactional(isolation = READ_COMMITTED)
    public void deleteUser(long id) {
        if (!deleteUserRepository.lockUser(id)) {
            throw BusinessLogicException.of(USER_NOT_FOUND);
        }

        if (!deleteUserRepository.deleteUser(id)) {
            throw BusinessLogicException.of(USER_HAS_BOOKINGS);
        }
    }

}
