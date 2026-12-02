package ru.mephi.hbs.booking.service;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import ru.mephi.hbs.booking.exception.BusinessLogicException;
import ru.mephi.hbs.booking.mapper.ToApiMapper;
import ru.mephi.hbs.booking.model.api.response.GetBookingApiResponse;
import ru.mephi.hbs.booking.model.sql.request.GetBookingSqlRequest;
import ru.mephi.hbs.booking.model.sql.response.BookingSqlResponse;
import ru.mephi.hbs.booking.repository.GetBookingRepository;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;
import static ru.mephi.hbs.booking.exception.BusinessErrorType.BOOKING_NOT_FOUND;

@ExtendWith(MockitoExtension.class)
class GetBookingServiceTest {

    private static final long USER_ID = 1L;
    private static final long BOOKING_ID = 2L;
    private static final GetBookingSqlRequest SQL_REQUEST = GetBookingSqlRequest.builder()
            .userId(USER_ID)
            .bookingId(BOOKING_ID)
            .build();

    @Mock
    GetBookingRepository getBookingRepository;

    @Mock
    ToApiMapper<BookingSqlResponse, GetBookingApiResponse> getBookingApiMapper;

    @InjectMocks
    GetBookingService getBookingService;

    @Test
    @DisplayName("Метод ищет бронирование по идентификаторам брони и владельца")
    void getBooking_shouldReturnOwnBooking() {
        BookingSqlResponse row = BookingSqlResponse.builder().id(BOOKING_ID).build();
        GetBookingApiResponse expected = GetBookingApiResponse.builder().id(BOOKING_ID).build();
        when(getBookingRepository.getBooking(SQL_REQUEST)).thenReturn(Optional.of(row));
        when(getBookingApiMapper.toApi(row)).thenReturn(expected);

        GetBookingApiResponse response = getBookingService.getBooking(USER_ID, BOOKING_ID);

        assertEquals(expected, response);
    }

    @Test
    @DisplayName("Метод возвращает бизнес-ошибку, когда у пользователя нет такой брони")
    void getBooking_shouldRejectMissingBooking() {
        when(getBookingRepository.getBooking(SQL_REQUEST)).thenReturn(Optional.empty());

        BusinessLogicException exception = assertThrows(BusinessLogicException.class,
                () -> getBookingService.getBooking(USER_ID, BOOKING_ID));

        assertEquals(BOOKING_NOT_FOUND, exception.getErrorType());
        verifyNoInteractions(getBookingApiMapper);
    }

}
