package ru.mephi.hbs.booking.controller;

import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import ru.mephi.hbs.booking.annotation.Admin;
import ru.mephi.hbs.booking.model.api.request.CreateUserApiRequest;
import ru.mephi.hbs.booking.model.api.response.CreateUserApiResponse;
import ru.mephi.hbs.booking.service.CreateUserService;

import static lombok.AccessLevel.PRIVATE;
import static org.springframework.http.HttpStatus.CREATED;

@RestController
@RequiredArgsConstructor
@FieldDefaults(level = PRIVATE, makeFinal = true)
public class UserController {

    public static final String CREATE_USER = "/api/user";

    CreateUserService createUserService;

    @Admin
    @PostMapping(CREATE_USER)
    @Operation(summary = "создание пользователя администратором")
    public ResponseEntity<CreateUserApiResponse> createUser(@RequestBody @Valid CreateUserApiRequest request) {
        return ResponseEntity.status(CREATED).body(createUserService.createUser(request));
    }

}
