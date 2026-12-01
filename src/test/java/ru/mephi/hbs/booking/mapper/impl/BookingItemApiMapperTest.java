package ru.mephi.hbs.booking.mapper.impl;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import ru.mephi.hbs.booking.model.api.response.GetBookingsApiResponse.BookingItemApiResponse;
import ru.mephi.hbs.booking.model.sql.response.GetBookingsSqlResponse;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static ru.mephi.hbs.booking.enums.BookingStatus.CONFIRMED;

class BookingItemApiMapperTest {

    private static final long BOOKING_ID = 1L;
    private static final long ROOM_ID = 2L;
    private static final LocalDate START_DATE = LocalDate.of(2026, 12, 3);
    private static final LocalDate END_DATE = START_DATE.plusDays(1);

    private final BookingItemApiMapper mapper = new BookingItemApiMapper();

    @Test
    @DisplayName("Поля записи о бронировании переносятся в элемент ответа")
    void toApi_shouldMapBookingFields() {
        GetBookingsSqlResponse source = GetBookingsSqlResponse.builder()
                .id(BOOKING_ID)
                .roomId(ROOM_ID)
                .startDate(START_DATE)
                .endDate(END_DATE)
                .status(CONFIRMED)
                .build();

        BookingItemApiResponse response = mapper.toApi(source);

        assertEquals(BOOKING_ID, response.id());
        assertEquals(ROOM_ID, response.roomId());
        assertEquals(START_DATE, response.startDate());
        assertEquals(END_DATE, response.endDate());
        assertEquals(CONFIRMED, response.status());
    }

}
