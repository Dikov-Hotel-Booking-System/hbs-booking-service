package ru.mephi.hbs.booking.model.sql.request;

import lombok.Builder;

@Builder
public record GetBookingsSqlRequest(

        long userId,
        int limit,
        long offset

) {}
