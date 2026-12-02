package ru.mephi.hbs.booking.mapper.impl;

import jakarta.annotation.Nonnull;
import ru.mephi.hbs.booking.annotation.Mapper;
import ru.mephi.hbs.booking.mapper.ToApiMapper;
import ru.mephi.hbs.booking.model.api.response.GetBookingsApiResponse.BookingItemApiResponse;
import ru.mephi.hbs.booking.model.sql.response.BookingSqlResponse;

@Mapper
public class BookingItemApiMapper implements ToApiMapper<BookingSqlResponse, BookingItemApiResponse> {

    @Override
    public BookingItemApiResponse toApi(@Nonnull BookingSqlResponse source) {
        return BookingItemApiResponse.builder()
                .id(source.id())
                .roomId(source.roomId())
                .startDate(source.startDate())
                .endDate(source.endDate())
                .status(source.status())
                .build();
    }

}
