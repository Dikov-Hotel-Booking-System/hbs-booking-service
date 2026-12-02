package ru.mephi.hbs.booking.repository.impl;

import jakarta.annotation.Nonnull;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;
import ru.mephi.hbs.booking.enums.BookingStatus;
import ru.mephi.hbs.booking.model.sql.request.GetBookingSqlRequest;
import ru.mephi.hbs.booking.model.sql.response.BookingSqlResponse;
import ru.mephi.hbs.booking.repository.GetBookingRepository;

import java.time.LocalDate;
import java.util.Optional;

import static lombok.AccessLevel.PRIVATE;
import static ru.mephi.hbs.booking.enums.QueryPath.GET_BOOKING;

@Repository
@RequiredArgsConstructor
@FieldDefaults(level = PRIVATE, makeFinal = true)
public class GetBookingJdbcRepository implements GetBookingRepository {

    JdbcClient jdbcClient;

    @Override
    public Optional<BookingSqlResponse> getBooking(@Nonnull GetBookingSqlRequest request) {
        return jdbcClient.sql(GET_BOOKING.sql())
                .param("id", request.bookingId())
                .param("user_id", request.userId())
                .query((rs, rowNum) -> BookingSqlResponse.builder()
                        .id(rs.getLong("id"))
                        .roomId(rs.getLong("room_id"))
                        .startDate(rs.getObject("start_date", LocalDate.class))
                        .endDate(rs.getObject("end_date", LocalDate.class))
                        .status(BookingStatus.valueOf(rs.getString("status")))
                        .build()
                )
                .optional();
    }

}
