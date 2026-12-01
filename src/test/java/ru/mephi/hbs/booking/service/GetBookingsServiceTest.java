package ru.mephi.hbs.booking.service;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import ru.mephi.hbs.booking.mapper.ToApiMapper;
import ru.mephi.hbs.booking.model.api.response.GetBookingsApiResponse;
import ru.mephi.hbs.booking.model.api.response.GetBookingsApiResponse.BookingItemApiResponse;
import ru.mephi.hbs.booking.model.sql.response.GetBookingsSqlResponse;
import ru.mephi.hbs.booking.repository.GetBookingsRepository;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class GetBookingsServiceTest {

    private static final long USER_ID = 1L;
    private static final long BOOKING_ID = 2L;

    @Mock
    GetBookingsRepository getBookingsRepository;

    @Mock
    ToApiMapper<GetBookingsSqlResponse, BookingItemApiResponse> bookingItemApiMapper;

    @InjectMocks
    GetBookingsService getBookingsService;

    @Test
    @DisplayName("Метод запрашивает брони владельца и преобразует результат")
    void bookingsFound_shouldReturnMappedBookings() {
        GetBookingsSqlResponse row = GetBookingsSqlResponse.builder().id(BOOKING_ID).build();
        BookingItemApiResponse item = BookingItemApiResponse.builder().id(BOOKING_ID).build();

        when(getBookingsRepository.getBookings(USER_ID)).thenReturn(List.of(row));
        when(bookingItemApiMapper.toApi(row)).thenReturn(item);

        GetBookingsApiResponse response = getBookingsService.getBookings(USER_ID);

        assertEquals(List.of(item), response.bookings());
    }

    @Test
    @DisplayName("Если бронирований нет, метод возвращает пустой список")
    void bookingsNotFound_shouldReturnEmptyList() {
        when(getBookingsRepository.getBookings(USER_ID)).thenReturn(List.of());

        GetBookingsApiResponse response = getBookingsService.getBookings(USER_ID);

        assertEquals(List.of(), response.bookings());
        verifyNoInteractions(bookingItemApiMapper);
    }

}
