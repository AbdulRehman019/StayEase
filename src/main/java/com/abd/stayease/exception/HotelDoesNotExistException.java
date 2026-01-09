package com.abd.stayease.exception;

public class HotelDoesNotExistException extends RuntimeException {
    public HotelDoesNotExistException(Long hotelId) {
        super("Hotel with id: " + hotelId + " does not exist!");
    }
}
