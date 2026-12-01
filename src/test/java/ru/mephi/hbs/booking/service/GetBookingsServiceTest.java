package ru.mephi.hbs.booking.service;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import ru.mephi.hbs.booking.mapper.ToApiMapper;
import ru.mephi.hbs.booking.model.api.request.GetBookingsApiRequest;
import ru.mephi.hbs.booking.model.api.response.GetBookingsApiResponse;
import ru.mephi.hbs.booking.model.api.response.GetBookingsApiResponse.BookingItemApiResponse;
import ru.mephi.hbs.booking.model.sql.request.GetBookingsSqlRequest;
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
    private static final int FIRST_PAGE = 0;
    private static final int DEFAULT_SIZE = 20;
    private static final long FIRST_PAGE_OFFSET = 0L;

    @Mock
    GetBookingsRepository getBookingsRepository;

    @Mock
    ToApiMapper<GetBookingsSqlResponse, BookingItemApiResponse> bookingItemApiMapper;

    @InjectMocks
    GetBookingsService getBookingsService;

    @Test
    @DisplayName("При пустых параметрах метод запрашивает первую страницу броней владельца")
    void bookingsFound_shouldReturnMappedBookings() {
        GetBookingsSqlResponse row = GetBookingsSqlResponse.builder().id(BOOKING_ID).build();
        BookingItemApiResponse item = BookingItemApiResponse.builder().id(BOOKING_ID).build();

        when(getBookingsRepository.getBookings(sqlRequest(DEFAULT_SIZE, FIRST_PAGE_OFFSET))).thenReturn(List.of(row));
        when(getBookingsRepository.countBookings(USER_ID)).thenReturn(1L);
        when(bookingItemApiMapper.toApi(row)).thenReturn(item);

        GetBookingsApiResponse response = getBookingsService.getBookings(USER_ID, new GetBookingsApiRequest(null, null));

        assertEquals(FIRST_PAGE, response.page());
        assertEquals(DEFAULT_SIZE, response.size());
        assertEquals(1L, response.totalElements());
        assertEquals(1L, response.totalPages());
        assertEquals(List.of(item), response.bookings());
    }

    @Test
    @DisplayName("Метод рассчитывает смещение и округляет число страниц вверх")
    void pageRequested_shouldCalculateOffsetAndTotalPages() {
        int page = 1;
        int size = 2;
        long totalElements = 3L;

        when(getBookingsRepository.getBookings(sqlRequest(size, 2L))).thenReturn(List.of());
        when(getBookingsRepository.countBookings(USER_ID)).thenReturn(totalElements);

        GetBookingsApiRequest request = GetBookingsApiRequest.builder()
                .page(page)
                .size(size)
                .build();
        GetBookingsApiResponse response = getBookingsService.getBookings(USER_ID, request);

        assertEquals(page, response.page());
        assertEquals(size, response.size());
        assertEquals(totalElements, response.totalElements());
        assertEquals(2L, response.totalPages());
    }

    @Test
    @DisplayName("Если бронирований нет, метод возвращает пустой список")
    void bookingsNotFound_shouldReturnEmptyList() {
        when(getBookingsRepository.getBookings(sqlRequest(DEFAULT_SIZE, FIRST_PAGE_OFFSET))).thenReturn(List.of());
        when(getBookingsRepository.countBookings(USER_ID)).thenReturn(0L);

        GetBookingsApiResponse response = getBookingsService.getBookings(USER_ID, new GetBookingsApiRequest(null, null));

        assertEquals(0L, response.totalElements());
        assertEquals(0L, response.totalPages());
        assertEquals(List.of(), response.bookings());
        verifyNoInteractions(bookingItemApiMapper);
    }

    private static GetBookingsSqlRequest sqlRequest(int limit, long offset) {
        return GetBookingsSqlRequest.builder()
                .userId(USER_ID)
                .limit(limit)
                .offset(offset)
                .build();
    }

}
