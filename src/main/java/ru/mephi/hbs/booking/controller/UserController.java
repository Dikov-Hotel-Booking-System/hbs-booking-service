package ru.mephi.hbs.booking.controller;

import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import ru.mephi.hbs.booking.annotation.Admin;
import ru.mephi.hbs.booking.model.api.request.CreateUserApiRequest;
import ru.mephi.hbs.booking.model.api.request.UpdateUserApiRequest;
import ru.mephi.hbs.booking.model.api.response.CreateUserApiResponse;
import ru.mephi.hbs.booking.model.api.response.UpdateUserApiResponse;
import ru.mephi.hbs.booking.service.CreateUserService;
import ru.mephi.hbs.booking.service.UpdateUserService;

import static lombok.AccessLevel.PRIVATE;
import static org.springframework.http.HttpStatus.CREATED;

@RestController
@RequiredArgsConstructor
@FieldDefaults(level = PRIVATE, makeFinal = true)
public class UserController {

    public static final String CREATE_USER = "/api/user";
    public static final String UPDATE_USER = "/api/user";

    CreateUserService createUserService;
    UpdateUserService updateUserService;

    @Admin
    @PostMapping(CREATE_USER)
    @Operation(summary = "создание пользователя администратором")
    public ResponseEntity<CreateUserApiResponse> createUser(@RequestBody @Valid CreateUserApiRequest request) {
        return ResponseEntity.status(CREATED).body(createUserService.createUser(request));
    }

    @Admin
    @PatchMapping(UPDATE_USER)
    @Operation(summary = "обновление пользователя администратором")
    public ResponseEntity<UpdateUserApiResponse> updateUser(@RequestBody @Valid UpdateUserApiRequest request) {
        return ResponseEntity.ok(updateUserService.updateUser(request));
    }

}
