package ru.mephi.hbs.booking.service;

import jakarta.annotation.Nonnull;
import jakarta.annotation.Nullable;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.jspecify.annotations.NonNull;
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
        validateRequest(request);

        UpdateUserSqlResponse user = updateUserRepository.updateUser(UpdateUserSqlRequest.builder()
                        .id(request.id())
                        .username(request.username())
                        .passwordHash(hashPassword(request.password()))
                        .role(roleName(request.role()))
                        .build()
                )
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

    private void validateRequest(@NonNull UpdateUserApiRequest request) {
        String username = request.username();

        boolean hasChanges = username != null
                || request.password() != null
                || request.role() != null;
        if (!hasChanges) {
            throw BusinessLogicException.of(USER_UPDATE_FIELDS_REQUIRED);
        }

        if (username == null) {
            return;
        }

        CheckUsernameConflictSqlRequest sqlRequest = CheckUsernameConflictSqlRequest.builder()
                .id(request.id())
                .username(username)
                .build();

        lockUsernameRepositorySlice.lockUsername(username);
        if (updateUserRepository.hasUsernameConflict(sqlRequest)) {
            throw BusinessLogicException.of(USERNAME_ALREADY_EXISTS);
        }
    }

}
