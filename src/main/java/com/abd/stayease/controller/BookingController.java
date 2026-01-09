package com.abd.stayease.controller;

import com.abd.stayease.dto.BookingRequest;
import com.abd.stayease.dto.BookingResponse;
import com.abd.stayease.service.IBookingService;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

public class BookingController {
    private final IBookingService bookingService;

    public BookingController(IBookingService bookingService) {
        this.bookingService = bookingService;
    }

    /* ========== CUSTOMER ========== */

    @PreAuthorize("hasRole('CUSTOMER')")
    @PostMapping("/hotels/{hotelId}")
    public BookingResponse bookARoom(
            @PathVariable Long hotelId,
            @RequestBody @Valid BookingRequest request,
            Authentication authentication) {

        String email = authentication.getName();
        return bookingService.bookARoom(email, hotelId, request);
    }

    /* ========== HOTEL MANAGER ========== */

    @PreAuthorize("hasRole('HOTEL_MANAGER')")
    @PutMapping("/{bookingId}/cancel")
    public void cancelBooking(@PathVariable Long bookingId) {
        bookingService.cancelARoom(bookingId);
    }
}
