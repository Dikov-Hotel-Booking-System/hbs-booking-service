package ru.mephi.hbs.booking.mapper.impl;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import ru.mephi.hbs.booking.model.api.response.GetBookingApiResponse;
import ru.mephi.hbs.booking.model.sql.response.BookingSqlResponse;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static ru.mephi.hbs.booking.enums.BookingStatus.CONFIRMED;

class GetBookingApiMapperTest {

    private static final long BOOKING_ID = 1L;
    private static final long ROOM_ID = 2L;
    private static final LocalDate START_DATE = LocalDate.of(2026, 12, 5);
    private static final LocalDate END_DATE = LocalDate.of(2026, 12, 6);

    private final GetBookingApiMapper mapper = new GetBookingApiMapper();

    @Test
    @DisplayName("Маппер переносит данные бронирования в ответ")
    void toApi_shouldMapBooking() {
        BookingSqlResponse source = BookingSqlResponse.builder()
                .id(BOOKING_ID)
                .roomId(ROOM_ID)
                .startDate(START_DATE)
                .endDate(END_DATE)
                .status(CONFIRMED)
                .build();
        GetBookingApiResponse expected = GetBookingApiResponse.builder()
                .id(BOOKING_ID)
                .roomId(ROOM_ID)
                .startDate(START_DATE)
                .endDate(END_DATE)
                .status(CONFIRMED)
                .build();

        GetBookingApiResponse response = mapper.toApi(source);

        assertEquals(expected, response);
    }

}
