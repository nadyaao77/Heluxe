package com.example.heluxe.service;

import com.example.heluxe.dto.BookingConfirmationResponse;
import com.example.heluxe.model.Booking;
import com.example.heluxe.model.BookingStatus;
import com.example.heluxe.repository.BookingRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class BookingConfirmationService {

    private final BookingRepository bookingRepository;

    public BookingConfirmationService(
            BookingRepository bookingRepository) {
        this.bookingRepository = bookingRepository;
    }

    @Transactional(readOnly = true)
    public BookingConfirmationResponse getConfirmation(Long id) {

        Booking booking = bookingRepository.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Booking blev ikke fundet"));

        if (booking.getStatus() != BookingStatus.CONFIRMED) {
            throw new IllegalStateException(
                    "Bookingen er ikke bekræftet");
        }

        return BookingConfirmationResponse.from(booking);
    }
}
