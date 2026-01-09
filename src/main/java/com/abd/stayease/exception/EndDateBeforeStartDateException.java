package com.abd.stayease.exception;

public class EndDateBeforeStartDateException extends RuntimeException {
    public EndDateBeforeStartDateException() {
        super("End date can not be before Start date!");
    }
}
