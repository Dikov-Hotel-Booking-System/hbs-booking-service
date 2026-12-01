package ru.mephi.hbs.booking.repository;

import jakarta.annotation.Nonnull;
import ru.mephi.hbs.booking.model.sql.request.GetBookingsSqlRequest;
import ru.mephi.hbs.booking.model.sql.response.GetBookingsSqlResponse;

import java.util.List;

public interface GetBookingsRepository {

    List<GetBookingsSqlResponse> getBookings(@Nonnull GetBookingsSqlRequest request);

    long countBookings(long userId);

}
