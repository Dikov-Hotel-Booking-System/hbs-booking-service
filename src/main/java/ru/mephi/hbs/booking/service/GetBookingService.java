package ru.mephi.hbs.booking.service;

import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.mephi.hbs.booking.exception.BusinessLogicException;
import ru.mephi.hbs.booking.mapper.ToApiMapper;
import ru.mephi.hbs.booking.model.api.response.GetBookingApiResponse;
import ru.mephi.hbs.booking.model.sql.request.GetBookingSqlRequest;
import ru.mephi.hbs.booking.model.sql.response.BookingSqlResponse;
import ru.mephi.hbs.booking.repository.GetBookingRepository;

import static lombok.AccessLevel.PRIVATE;
import static ru.mephi.hbs.booking.exception.BusinessErrorType.BOOKING_NOT_FOUND;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = PRIVATE, makeFinal = true)
public class GetBookingService {

    GetBookingRepository getBookingRepository;

    ToApiMapper<BookingSqlResponse, GetBookingApiResponse> getBookingApiMapper;

    @Transactional(readOnly = true)
    public GetBookingApiResponse getBooking(long userId, long bookingId) {
        GetBookingSqlRequest request = GetBookingSqlRequest.builder()
                .userId(userId)
                .bookingId(bookingId)
                .build();

        BookingSqlResponse booking = getBookingRepository.getBooking(request)
                .orElseThrow(() -> BusinessLogicException.of(BOOKING_NOT_FOUND));

        return getBookingApiMapper.toApi(booking);
    }

}
