package com.abd.stayease.dto;

import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
public class BookingResponse {
    private Long id;
    private Long userId;
    private Long hotelId;
    private String status;

    private LocalDateTime bookingDate;
    private LocalDate startDate;
    private LocalDate endDate;

    private Integer numberOfDays;
}
