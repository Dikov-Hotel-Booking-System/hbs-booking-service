package ru.mephi.hbs.booking.repository;

import jakarta.annotation.Nonnull;
import ru.mephi.hbs.booking.model.sql.request.GetBookingSqlRequest;
import ru.mephi.hbs.booking.model.sql.response.BookingSqlResponse;

import java.util.Optional;

public interface GetBookingRepository {

    Optional<BookingSqlResponse> getBooking(@Nonnull GetBookingSqlRequest request);

}
