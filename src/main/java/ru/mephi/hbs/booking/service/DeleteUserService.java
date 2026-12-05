package ru.mephi.hbs.booking.service;

import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.mephi.hbs.booking.exception.BusinessLogicException;
import ru.mephi.hbs.booking.repository.DeleteUserRepository;

import static lombok.AccessLevel.PRIVATE;
import static ru.mephi.hbs.booking.exception.BusinessErrorType.USER_HAS_BOOKINGS;
import static ru.mephi.hbs.booking.exception.BusinessErrorType.USER_NOT_FOUND;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = PRIVATE, makeFinal = true)
public class DeleteUserService {

    DeleteUserRepository deleteUserRepository;

    @Transactional
    public void deleteUser(long id) {
        boolean deleted;
        try {
            deleted = deleteUserRepository.deleteUser(id);
        } catch (DataIntegrityViolationException exception) {
            throw BusinessLogicException.of(USER_HAS_BOOKINGS);
        }

        if (!deleted) {
            throw BusinessLogicException.of(USER_NOT_FOUND);
        }
    }

}
