package ru.mephi.hbs.booking.service;

import jakarta.annotation.Nonnull;
import jakarta.annotation.Nullable;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.mephi.hbs.booking.enums.UserRole;
import ru.mephi.hbs.booking.exception.BusinessLogicException;
import ru.mephi.hbs.booking.mapper.ToApiMapper;
import ru.mephi.hbs.booking.model.api.request.UpdateUserApiRequest;
import ru.mephi.hbs.booking.model.api.response.UpdateUserApiResponse;
import ru.mephi.hbs.booking.model.sql.request.CheckUsernameConflictSqlRequest;
import ru.mephi.hbs.booking.model.sql.request.UpdateUserSqlRequest;
import ru.mephi.hbs.booking.model.sql.response.UpdateUserSqlResponse;
import ru.mephi.hbs.booking.repository.UpdateUserRepository;
import ru.mephi.hbs.booking.repository.slice.LockUsernameRepositorySlice;

import static lombok.AccessLevel.PRIVATE;
import static ru.mephi.hbs.booking.exception.BusinessErrorType.USERNAME_ALREADY_EXISTS;
import static ru.mephi.hbs.booking.exception.BusinessErrorType.USER_NOT_FOUND;
import static ru.mephi.hbs.booking.exception.BusinessErrorType.USER_UPDATE_FIELDS_REQUIRED;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = PRIVATE, makeFinal = true)
public class UpdateUserService {

    UpdateUserRepository updateUserRepository;
    LockUsernameRepositorySlice lockUsernameRepositorySlice;

    ToApiMapper<UpdateUserSqlResponse, UpdateUserApiResponse> updateUserApiMapper;

    PasswordEncoder passwordEncoder;

    @Transactional
    public UpdateUserApiResponse updateUser(@Nonnull UpdateUserApiRequest request) {
        long id = request.id();
        String username = request.username();
        String password = request.password();
        UserRole role = request.role();

        boolean hasChanges = username != null || password != null || role != null;
        if (!hasChanges) {
            throw BusinessLogicException.of(USER_UPDATE_FIELDS_REQUIRED);
        }

        checkUsername(id, username);

        UpdateUserSqlRequest sqlRequest = UpdateUserSqlRequest.builder()
                .id(id)
                .username(username)
                .passwordHash(hashPassword(password))
                .role(roleName(role))
                .build();

        UpdateUserSqlResponse user = updateUserRepository.updateUser(sqlRequest)
                .orElseThrow(() -> BusinessLogicException.of(USER_NOT_FOUND));

        return updateUserApiMapper.toApi(user);
    }

    @Nullable
    private String hashPassword(@Nullable String password) {
        if (password == null) {
            return null;
        }

        return passwordEncoder.encode(password);
    }

    @Nullable
    private static String roleName(@Nullable UserRole role) {
        if (role == null) {
            return null;
        }

        return role.name();
    }

    private void checkUsername(long id, @Nullable String username) {
        if (username == null) {
            return;
        }

        CheckUsernameConflictSqlRequest sqlRequest = CheckUsernameConflictSqlRequest.builder()
                .id(id)
                .username(username)
                .build();

        lockUsernameRepositorySlice.lockUsername(username);
        if (updateUserRepository.hasUsernameConflict(sqlRequest)) {
            throw BusinessLogicException.of(USERNAME_ALREADY_EXISTS);
        }
    }

}
