package ru.mephi.hbs.booking.service;

import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.mephi.hbs.booking.mapper.ToApiMapper;
import ru.mephi.hbs.booking.model.api.response.GetBookingsApiResponse;
import ru.mephi.hbs.booking.model.api.response.GetBookingsApiResponse.BookingItemApiResponse;
import ru.mephi.hbs.booking.model.sql.response.GetBookingsSqlResponse;
import ru.mephi.hbs.booking.repository.GetBookingsRepository;

import java.util.List;

import static lombok.AccessLevel.PRIVATE;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = PRIVATE, makeFinal = true)
public class GetBookingsService {

    GetBookingsRepository getBookingsRepository;

    ToApiMapper<GetBookingsSqlResponse, BookingItemApiResponse> bookingItemApiMapper;

    @Transactional(readOnly = true)
    public GetBookingsApiResponse getBookings(long userId) {
        List<BookingItemApiResponse> bookings = getBookingsRepository.getBookings(userId)
                .stream()
                .map(bookingItemApiMapper::toApi)
                .toList();

        return GetBookingsApiResponse.builder()
                .bookings(bookings)
                .build();
    }

}
