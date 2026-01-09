package com.abd.stayease.exception;

public class BookingAlreadyCancelledException extends RuntimeException {
    public BookingAlreadyCancelledException(Long bookingId) {
        super("Booking for id: " + bookingId + " is already cancelled!");
    }
}
