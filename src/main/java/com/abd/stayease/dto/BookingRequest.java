package com.abd.stayease.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.time.LocalDate;

@Data
public class BookingRequest {
    @NotBlank(message = "Start Date is required!")
    private LocalDate startDate;

    @NotBlank(message = "End Date is required!")
    private LocalDate endDate;
}
