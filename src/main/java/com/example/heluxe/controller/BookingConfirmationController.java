
package com.example.heluxe.controller;

import com.example.heluxe.dto.BookingConfirmationResponse;
import com.example.heluxe.service.BookingConfirmationService;
import jakarta.servlet.http.HttpSession;
import org.springframework.http.CacheControl;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/bookings")
public class BookingConfirmationController {

    private final BookingConfirmationService confirmationService;

    public BookingConfirmationController(
            BookingConfirmationService confirmationService) {
        this.confirmationService = confirmationService;
    }

    @GetMapping("/confirmation")
    public ResponseEntity<BookingConfirmationResponse> getConfirmation(
            HttpSession session) {

        Long bookingId = (Long) session.getAttribute("confirmedBookingId");

        if (bookingId == null) {
            return ResponseEntity.notFound().build();
        }

        try {
            BookingConfirmationResponse confirmation =
                    confirmationService.getConfirmation(bookingId);

            return ResponseEntity.ok()
                    .cacheControl(CacheControl.noStore())
                    .body(confirmation);

        } catch (IllegalArgumentException e) {
            return ResponseEntity.notFound().build();

        } catch (IllegalStateException e) {
            return ResponseEntity.status(409).build();
        }
    }
}

