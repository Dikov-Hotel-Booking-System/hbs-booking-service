package ru.mephi.hbs.booking.model.client.request;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;

import java.time.LocalDate;

@Builder
public record ReleaseRoomClientRequest(

        @JsonProperty("booking_id")
        long bookingId,

        @JsonProperty("start_date")
        LocalDate startDate,

        @JsonProperty("end_date")
        LocalDate endDate

) {}
