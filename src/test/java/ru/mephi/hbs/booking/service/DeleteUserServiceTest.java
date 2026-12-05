package ru.mephi.hbs.booking.service;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.dao.DataIntegrityViolationException;
import ru.mephi.hbs.booking.exception.BusinessLogicException;
import ru.mephi.hbs.booking.repository.DeleteUserRepository;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static ru.mephi.hbs.booking.exception.BusinessErrorType.USER_HAS_BOOKINGS;
import static ru.mephi.hbs.booking.exception.BusinessErrorType.USER_NOT_FOUND;

@ExtendWith(MockitoExtension.class)
class DeleteUserServiceTest {

    private static final long USER_ID = 1L;

    @Mock
    DeleteUserRepository deleteUserRepository;

    @InjectMocks
    DeleteUserService deleteUserService;

    @Test
    @DisplayName("Пользователь удаляется по идентификатору")
    void deleteUser_shouldDeleteUser() {
        when(deleteUserRepository.deleteUser(USER_ID)).thenReturn(true);

        deleteUserService.deleteUser(USER_ID);

        verify(deleteUserRepository).deleteUser(USER_ID);
    }

    @Test
    @DisplayName("Отсутствующая учётная запись возвращает бизнес-ошибку")
    void deleteUser_shouldRejectMissingUser() {
        when(deleteUserRepository.deleteUser(USER_ID)).thenReturn(false);

        BusinessLogicException exception = assertThrows(BusinessLogicException.class,
                () -> deleteUserService.deleteUser(USER_ID));

        assertEquals(USER_NOT_FOUND, exception.getErrorType());
    }

    @Test
    @DisplayName("Наличие бронирований возвращает бизнес-ошибку")
    void deleteUser_shouldRejectUserWithBookings() {
        when(deleteUserRepository.deleteUser(USER_ID)).thenThrow(DataIntegrityViolationException.class);

        BusinessLogicException exception = assertThrows(BusinessLogicException.class,
                () -> deleteUserService.deleteUser(USER_ID));

        assertEquals(USER_HAS_BOOKINGS, exception.getErrorType());
    }

}
