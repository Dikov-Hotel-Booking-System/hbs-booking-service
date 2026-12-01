package ru.mephi.hbs.booking.repository;

import ru.mephi.hbs.booking.model.sql.response.GetBookingsSqlResponse;

import java.util.List;

public interface GetBookingsRepository {

    List<GetBookingsSqlResponse> getBookings(long userId);

}
