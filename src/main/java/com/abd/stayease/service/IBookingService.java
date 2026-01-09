package com.abd.stayease.service;

import com.abd.stayease.dto.BookingRequest;
import com.abd.stayease.dto.BookingResponse;

public interface IBookingService {
    BookingResponse bookARoom(String email, Long hotelId, BookingRequest bookingRequest);
    void cancelARoom(Long bookingId);
}
