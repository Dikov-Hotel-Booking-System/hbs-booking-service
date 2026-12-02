package ru.mephi.hbs.booking.model.api.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;
import ru.mephi.hbs.booking.enums.BookingStatus;

import java.time.LocalDate;

@Builder
public record GetBookingApiResponse(

        @JsonProperty(value = "id", required = true)
        Long id,

        @JsonProperty(value = "room_id", required = true)
        Long roomId,

        @JsonProperty(value = "start_date", required = true)
        LocalDate startDate,

        @JsonProperty(value = "end_date", required = true)
        LocalDate endDate,

        @JsonProperty(value = "status", required = true)
        BookingStatus status

) {}
