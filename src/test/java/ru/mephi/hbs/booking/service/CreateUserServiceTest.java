package ru.mephi.hbs.booking.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InOrder;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import ru.mephi.hbs.booking.exception.BusinessLogicException;
import ru.mephi.hbs.booking.mapper.ToApiMapper;
import ru.mephi.hbs.booking.model.api.request.CreateUserApiRequest;
import ru.mephi.hbs.booking.model.api.response.CreateUserApiResponse;
import ru.mephi.hbs.booking.model.sql.request.CreateUserSqlRequest;
import ru.mephi.hbs.booking.model.sql.response.CreateUserSqlResponse;
import ru.mephi.hbs.booking.repository.CreateUserRepository;
import ru.mephi.hbs.booking.repository.LockUsernameRepository;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.inOrder;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;
import static ru.mephi.hbs.booking.enums.UserRole.USER;
import static ru.mephi.hbs.booking.exception.BusinessErrorType.USERNAME_ALREADY_EXISTS;

@ExtendWith(MockitoExtension.class)
class CreateUserServiceTest {

    private static final long USER_ID = 1L;
    private static final String USERNAME = "username";
    private static final String PASSWORD = "password";
    private static final CreateUserApiRequest REQUEST = CreateUserApiRequest.builder()
            .username(USERNAME)
            .password(PASSWORD)
            .role(USER)
            .build();

    private final PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    @Mock
    CreateUserRepository createUserRepository;

    @Mock
    LockUsernameRepository lockUsernameRepository;

    @Mock
    ToApiMapper<CreateUserSqlResponse, CreateUserApiResponse> createUserApiMapper;

    private CreateUserService createUserService;

    @BeforeEach
    void setUp() {
        createUserService = new CreateUserService(
                createUserRepository,
                lockUsernameRepository,
                createUserApiMapper,
                passwordEncoder
        );
    }

    @Test
    @DisplayName("В репозиторий передаётся хэш пароля, а ответ содержит данные пользователя")
    void createUser_shouldStorePasswordHashAndMapResponse() {
        CreateUserSqlResponse row = CreateUserSqlResponse.builder()
                .id(USER_ID)
                .username(USERNAME)
                .role(USER.name())
                .build();
        CreateUserApiResponse expected = CreateUserApiResponse.builder()
                .id(USER_ID)
                .username(USERNAME)
                .role(USER)
                .build();
        when(createUserRepository.createUser(any(CreateUserSqlRequest.class))).thenReturn(Optional.of(row));
        when(createUserApiMapper.toApi(row)).thenReturn(expected);

        CreateUserApiResponse response = createUserService.createUser(REQUEST);

        ArgumentCaptor<CreateUserSqlRequest> captor = ArgumentCaptor.forClass(CreateUserSqlRequest.class);
        InOrder order = inOrder(lockUsernameRepository, createUserRepository);
        order.verify(lockUsernameRepository).lockUsername(USERNAME);
        order.verify(createUserRepository).createUser(captor.capture());
        CreateUserSqlRequest sqlRequest = captor.getValue();
        assertEquals(expected, response);
        assertEquals(USERNAME, sqlRequest.username());
        assertEquals(USER.name(), sqlRequest.role());
        assertNotEquals(PASSWORD, sqlRequest.passwordHash());
        assertTrue(passwordEncoder.matches(PASSWORD, sqlRequest.passwordHash()));
    }

    @Test
    @DisplayName("Метод отклоняет создание пользователя с занятым логином")
    void createUser_shouldRejectDuplicateUsername() {
        when(createUserRepository.createUser(any(CreateUserSqlRequest.class))).thenReturn(Optional.empty());

        BusinessLogicException exception = assertThrows(BusinessLogicException.class,
                () -> createUserService.createUser(REQUEST));

        assertEquals(USERNAME_ALREADY_EXISTS, exception.getErrorType());
        verifyNoInteractions(createUserApiMapper);
    }

}
