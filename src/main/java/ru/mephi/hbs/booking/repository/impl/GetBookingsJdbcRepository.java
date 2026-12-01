package ru.mephi.hbs.booking.repository.impl;

import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;
import ru.mephi.hbs.booking.enums.BookingStatus;
import ru.mephi.hbs.booking.model.sql.response.GetBookingsSqlResponse;
import ru.mephi.hbs.booking.repository.GetBookingsRepository;

import java.time.LocalDate;
import java.util.List;

import static lombok.AccessLevel.PRIVATE;
import static ru.mephi.hbs.booking.enums.QueryPath.GET_BOOKINGS;

@Repository
@RequiredArgsConstructor
@FieldDefaults(level = PRIVATE, makeFinal = true)
public class GetBookingsJdbcRepository implements GetBookingsRepository {

    JdbcClient jdbcClient;

    @Override
    public List<GetBookingsSqlResponse> getBookings(long userId) {
        return jdbcClient.sql(GET_BOOKINGS.sql())
                .param("user_id", userId)
                .query((rs, rowNum) -> GetBookingsSqlResponse.builder()
                        .id(rs.getLong("id"))
                        .roomId(rs.getLong("room_id"))
                        .startDate(rs.getObject("start_date", LocalDate.class))
                        .endDate(rs.getObject("end_date", LocalDate.class))
                        .status(BookingStatus.valueOf(rs.getString("status")))
                        .build()
                )
                .list();
    }

}
