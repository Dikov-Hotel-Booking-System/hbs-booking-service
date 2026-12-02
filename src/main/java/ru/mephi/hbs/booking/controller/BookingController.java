package ru.mephi.hbs.booking.controller;

import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RestController;
import ru.mephi.hbs.booking.annotation.UserId;
import ru.mephi.hbs.booking.model.api.request.GetBookingsApiRequest;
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
    @Operation(summary = "получение страницы своей истории бронирований")
    public ResponseEntity<GetBookingsApiResponse> getBookings(
            @UserId Long userId,
            @ModelAttribute @Valid GetBookingsApiRequest request
    ) {
        return ResponseEntity.ok(getBookingsService.getBookings(userId, request));
    }

}
