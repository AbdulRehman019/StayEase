package com.abd.stayease.exception;

public class NoBookingFoundException extends RuntimeException {
    public NoBookingFoundException(long bookingId) {
        super("No booking with id: " + bookingId + " exists!");
    }
}
