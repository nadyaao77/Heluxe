package com.example.heluxe.dto;

import com.example.heluxe.model.Booking;
import java.math.BigDecimal;
import java.time.LocalDateTime;

public record BookingConfirmationResponse(
        Long id,
        String customerName,
        String treatmentName,
        LocalDateTime startTime,
        LocalDateTime endTime,
        BigDecimal priceAtBooking,
        Integer durationAtBooking
) {

    public static BookingConfirmationResponse from(Booking booking) {

        return new BookingConfirmationResponse(
                booking.getId(),
                booking.getCustomerName(),
                booking.getTreatment().getName(),
                booking.getStartTime(),
                booking.getEndTime(),
                booking.getPriceAtBooking(),
                booking.getDurationAtBooking()
        );
    }
}
