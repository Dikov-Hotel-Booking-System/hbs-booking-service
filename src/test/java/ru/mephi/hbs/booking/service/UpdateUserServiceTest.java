package ru.mephi.hbs.booking.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import ru.mephi.hbs.booking.exception.BusinessLogicException;
import ru.mephi.hbs.booking.mapper.ToApiMapper;
import ru.mephi.hbs.booking.model.api.request.UpdateUserApiRequest;
import ru.mephi.hbs.booking.model.api.response.UpdateUserApiResponse;
import ru.mephi.hbs.booking.model.sql.request.UpdateUserSqlRequest;
import ru.mephi.hbs.booking.model.sql.response.UpdateUserSqlResponse;
import ru.mephi.hbs.booking.repository.UpdateUserRepository;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;
import static ru.mephi.hbs.booking.enums.UserRole.USER;
import static ru.mephi.hbs.booking.exception.BusinessErrorType.USERNAME_ALREADY_EXISTS;
import static ru.mephi.hbs.booking.exception.BusinessErrorType.USER_NOT_FOUND;

@ExtendWith(MockitoExtension.class)
class UpdateUserServiceTest {

    private static final long USER_ID = 1L;
    private static final String USERNAME = "username";
    private static final String PASSWORD = "password";
    private static final UpdateUserApiRequest UPDATE_USERNAME = UpdateUserApiRequest.builder()
            .id(USER_ID)
            .username(USERNAME)
            .build();

    private final PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    @Mock
    UpdateUserRepository updateUserRepository;

    @Mock
    ToApiMapper<UpdateUserSqlResponse, UpdateUserApiResponse> updateUserApiMapper;

    private UpdateUserService updateUserService;

    @BeforeEach
    void setUp() {
        updateUserService = new UpdateUserService(updateUserRepository, updateUserApiMapper, passwordEncoder);
    }

    @Test
    @DisplayName("Сервис передаёт на обновление только указанные поля")
    void updateUser_shouldUpdateOnlyProvidedFields() {
        UpdateUserSqlRequest sqlRequest = UpdateUserSqlRequest.builder()
                .id(USER_ID)
                .username(USERNAME)
                .build();
        UpdateUserSqlResponse row = UpdateUserSqlResponse.builder()
                .id(USER_ID)
                .username(USERNAME)
                .role(USER)
                .build();
        UpdateUserApiResponse expected = UpdateUserApiResponse.builder()
                .id(USER_ID)
                .username(USERNAME)
                .role(USER)
                .build();
        when(updateUserRepository.updateUser(sqlRequest)).thenReturn(Optional.of(row));
        when(updateUserApiMapper.toApi(row)).thenReturn(expected);

        assertEquals(expected, updateUserService.updateUser(UPDATE_USERNAME));
    }

    @Test
    @DisplayName("Сервис передаёт в репозиторий хэш нового пароля")
    void updateUser_shouldHashNewPassword() {
        UpdateUserApiRequest request = UpdateUserApiRequest.builder().id(USER_ID).password(PASSWORD).build();
        UpdateUserSqlResponse row = UpdateUserSqlResponse.builder()
                .id(USER_ID)
                .username(USERNAME)
                .role(USER)
                .build();
        when(updateUserRepository.updateUser(any(UpdateUserSqlRequest.class))).thenReturn(Optional.of(row));

        updateUserService.updateUser(request);

        ArgumentCaptor<UpdateUserSqlRequest> captor = ArgumentCaptor.forClass(UpdateUserSqlRequest.class);
        verify(updateUserRepository).updateUser(captor.capture());
        UpdateUserSqlRequest sqlRequest = captor.getValue();
        assertNotEquals(PASSWORD, sqlRequest.passwordHash());
        assertTrue(passwordEncoder.matches(PASSWORD, sqlRequest.passwordHash()));
        assertFalse(sqlRequest.toString().contains(sqlRequest.passwordHash()));
    }

    @Test
    @DisplayName("Отсутствующая учётная запись возвращает бизнес-ошибку")
    void updateUser_shouldRejectMissingUser() {
        when(updateUserRepository.updateUser(any(UpdateUserSqlRequest.class))).thenReturn(Optional.empty());

        BusinessLogicException exception = assertThrows(BusinessLogicException.class,
                () -> updateUserService.updateUser(UPDATE_USERNAME));

        assertEquals(USER_NOT_FOUND, exception.getErrorType());
        verifyNoInteractions(updateUserApiMapper);
    }

    @Test
    @DisplayName("Нарушение уникальности логина возвращает бизнес-ошибку")
    void updateUser_shouldRejectDuplicateUsername() {
        when(updateUserRepository.updateUser(any(UpdateUserSqlRequest.class)))
                .thenThrow(DuplicateKeyException.class);

        BusinessLogicException exception = assertThrows(BusinessLogicException.class,
                () -> updateUserService.updateUser(UPDATE_USERNAME));

        assertEquals(USERNAME_ALREADY_EXISTS, exception.getErrorType());
        verifyNoInteractions(updateUserApiMapper);
    }

}
