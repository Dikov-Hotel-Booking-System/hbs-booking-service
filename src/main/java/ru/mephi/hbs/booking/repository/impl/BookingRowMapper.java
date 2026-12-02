package ru.mephi.hbs.booking.repository.impl;

import ru.mephi.hbs.booking.enums.BookingStatus;
import ru.mephi.hbs.booking.model.sql.response.BookingSqlResponse;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;

final class BookingRowMapper {

    private BookingRowMapper() {}

    static BookingSqlResponse mapRow(ResultSet resultSet, int rowNumber) throws SQLException {
        return BookingSqlResponse.builder()
                .id(resultSet.getLong("id"))
                .roomId(resultSet.getLong("room_id"))
                .startDate(resultSet.getObject("start_date", LocalDate.class))
                .endDate(resultSet.getObject("end_date", LocalDate.class))
                .status(BookingStatus.valueOf(resultSet.getString("status")))
                .build();
    }

}
