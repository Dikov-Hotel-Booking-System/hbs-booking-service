package ru.mephi.hbs.booking.model.sql.response;

import jakarta.annotation.Nonnull;
import lombok.Builder;
import ru.mephi.hbs.booking.enums.BookingStatus;

import java.time.LocalDate;

@Builder
public record GetBookingsSqlResponse(

        @Nonnull
        Long id,

        @Nonnull
        Long roomId,

        @Nonnull
        LocalDate startDate,

        @Nonnull
        LocalDate endDate,

        @Nonnull
        BookingStatus status

) {}
