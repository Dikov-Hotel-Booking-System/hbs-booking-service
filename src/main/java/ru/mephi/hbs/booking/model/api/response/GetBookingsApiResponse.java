package ru.mephi.hbs.booking.model.api.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;
import ru.mephi.hbs.booking.enums.BookingStatus;

import java.time.LocalDate;
import java.util.List;

@Builder
public record GetBookingsApiResponse(

        @JsonProperty(value = "page", required = true)
        Integer page,

        @JsonProperty(value = "size", required = true)
        Integer size,

        @JsonProperty(value = "total_elements", required = true)
        Long totalElements,

        @JsonProperty(value = "total_pages", required = true)
        Long totalPages,

        @JsonProperty(value = "bookings", required = true)
        List<BookingItemApiResponse> bookings

) {

    @Builder
    public record BookingItemApiResponse(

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

}
