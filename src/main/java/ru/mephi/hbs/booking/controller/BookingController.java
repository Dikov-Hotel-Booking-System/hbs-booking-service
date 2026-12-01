package ru.mephi.hbs.booking.controller;

import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import ru.mephi.hbs.booking.model.api.response.GetBookingsApiResponse;
import ru.mephi.hbs.booking.service.GetBookingsService;

import static lombok.AccessLevel.PRIVATE;

@RestController
@RequiredArgsConstructor
@FieldDefaults(level = PRIVATE, makeFinal = true)
public class BookingController {

    public static final String GET_BOOKINGS = "/api/bookings";

    GetBookingsService getBookingsService;

    @GetMapping(GET_BOOKINGS)
    @Operation(summary = "получение своей истории бронирований")
    public ResponseEntity<GetBookingsApiResponse> getBookings(@AuthenticationPrincipal Jwt jwt) {
        return ResponseEntity.ok(getBookingsService.getBookings(Long.parseLong(jwt.getSubject())));
    }

}
