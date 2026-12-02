package ru.mephi.hbs.booking.mapper.impl;

import jakarta.annotation.Nonnull;
import ru.mephi.hbs.booking.annotation.Mapper;
import ru.mephi.hbs.booking.mapper.ToApiMapper;
import ru.mephi.hbs.booking.model.api.response.GetBookingApiResponse;
import ru.mephi.hbs.booking.model.sql.response.BookingSqlResponse;

@Mapper
public class GetBookingApiMapper implements ToApiMapper<BookingSqlResponse, GetBookingApiResponse> {

    @Override
    public GetBookingApiResponse toApi(@Nonnull BookingSqlResponse source) {
        return GetBookingApiResponse.builder()
                .id(source.id())
                .roomId(source.roomId())
                .startDate(source.startDate())
                .endDate(source.endDate())
                .status(source.status())
                .build();
    }

}
