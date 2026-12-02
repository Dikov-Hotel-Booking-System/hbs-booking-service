package ru.mephi.hbs.booking.repository.impl;

import jakarta.annotation.Nonnull;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;
import ru.mephi.hbs.booking.model.sql.request.GetBookingsSqlRequest;
import ru.mephi.hbs.booking.model.sql.response.BookingSqlResponse;
import ru.mephi.hbs.booking.repository.GetBookingsRepository;

import java.util.List;

import static lombok.AccessLevel.PRIVATE;
import static ru.mephi.hbs.booking.enums.QueryPath.COUNT_BOOKINGS;
import static ru.mephi.hbs.booking.enums.QueryPath.GET_BOOKINGS;

@Repository
@RequiredArgsConstructor
@FieldDefaults(level = PRIVATE, makeFinal = true)
public class GetBookingsJdbcRepository implements GetBookingsRepository {

    JdbcClient jdbcClient;

    @Override
    public List<BookingSqlResponse> getBookings(@Nonnull GetBookingsSqlRequest request) {
        return jdbcClient.sql(GET_BOOKINGS.sql())
                .param("user_id", request.userId())
                .param("limit", request.limit())
                .param("offset", request.offset())
                .query(BookingRowMapper::mapRow)
                .list();
    }

    @Override
    public long countBookings(long userId) {
        return jdbcClient.sql(COUNT_BOOKINGS.sql())
                .param("user_id", userId)
                .query(Long.class)
                .single();
    }

}
