package com.abd.stayease.exception;

public class RoomNotAvailableException extends RuntimeException {
    public RoomNotAvailableException() {
        super("Rooms are not available!");
    }
}
