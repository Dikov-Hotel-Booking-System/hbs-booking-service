package ru.mephi.hbs.booking.service;

import jakarta.annotation.Nonnull;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.mephi.hbs.booking.mapper.ToApiMapper;
import ru.mephi.hbs.booking.model.api.request.GetBookingsApiRequest;
import ru.mephi.hbs.booking.model.api.response.GetBookingsApiResponse;
import ru.mephi.hbs.booking.model.api.response.GetBookingsApiResponse.BookingItemApiResponse;
import ru.mephi.hbs.booking.model.sql.request.GetBookingsSqlRequest;
import ru.mephi.hbs.booking.model.sql.response.GetBookingsSqlResponse;
import ru.mephi.hbs.booking.repository.GetBookingsRepository;

import java.util.List;

import static java.util.Objects.requireNonNullElse;
import static lombok.AccessLevel.PRIVATE;
import static org.springframework.transaction.annotation.Isolation.REPEATABLE_READ;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = PRIVATE, makeFinal = true)
public class GetBookingsService {

    private static final int DEFAULT_PAGE = 0;
    private static final int DEFAULT_SIZE = 20;

    GetBookingsRepository getBookingsRepository;

    ToApiMapper<GetBookingsSqlResponse, BookingItemApiResponse> bookingItemApiMapper;

    @Transactional(readOnly = true, isolation = REPEATABLE_READ)
    public GetBookingsApiResponse getBookings(long userId, @Nonnull GetBookingsApiRequest request) {
        int page = requireNonNullElse(request.page(), DEFAULT_PAGE);
        int size = requireNonNullElse(request.size(), DEFAULT_SIZE);

        List<BookingItemApiResponse> bookings = getBookingsRepository.getBookings(GetBookingsSqlRequest.builder()
                        .userId(userId)
                        .limit(size)
                        .offset((long) page * size)
                        .build()
                )
                .stream()
                .map(bookingItemApiMapper::toApi)
                .toList();

        long totalElements = getBookingsRepository.countBookings(userId);

        return GetBookingsApiResponse.builder()
                .page(page)
                .size(size)
                .totalElements(totalElements)
                .totalPages(Math.ceilDiv(totalElements, size))
                .bookings(bookings)
                .build();
    }

}
