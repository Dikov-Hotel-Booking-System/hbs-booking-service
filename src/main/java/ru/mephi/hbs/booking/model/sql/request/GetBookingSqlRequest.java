package ru.mephi.hbs.booking.model.sql.request;

import lombok.Builder;

@Builder
public record GetBookingSqlRequest(

        long userId,

        long bookingId

) {}
