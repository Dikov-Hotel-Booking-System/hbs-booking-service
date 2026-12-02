package ru.mephi.hbs.booking.controller;

import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import ru.mephi.hbs.booking.annotation.UserId;
import ru.mephi.hbs.booking.model.api.request.GetBookingsApiRequest;
import ru.mephi.hbs.booking.model.api.response.GetBookingApiResponse;
import ru.mephi.hbs.booking.model.api.response.GetBookingsApiResponse;
import ru.mephi.hbs.booking.service.GetBookingService;
import ru.mephi.hbs.booking.service.GetBookingsService;

import static lombok.AccessLevel.PRIVATE;

@RestController
@RequiredArgsConstructor
@FieldDefaults(level = PRIVATE, makeFinal = true)
public class BookingController {

    public static final String GET_BOOKINGS = "/api/bookings";
    public static final String GET_BOOKING = "/api/booking/{id}";

    GetBookingsService getBookingsService;
    GetBookingService getBookingService;

    @GetMapping(GET_BOOKINGS)
    @Operation(summary = "получение страницы своей истории бронирований")
    public ResponseEntity<GetBookingsApiResponse> getBookings(
            @UserId Long userId,
            @ModelAttribute @Valid GetBookingsApiRequest request
    ) {
        return ResponseEntity.ok(getBookingsService.getBookings(userId, request));
    }

    @GetMapping(GET_BOOKING)
    @Operation(summary = "получение своего бронирования по идентификатору")
    public ResponseEntity<GetBookingApiResponse> getBooking(
            @UserId Long userId,
            @PathVariable("id") @Min(1) long id
    ) {
        return ResponseEntity.ok(getBookingService.getBooking(userId, id));
    }

}
