package com.abd.stayease.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class HotelRequest {
    @NotBlank
    private String hotelName;
    @NotBlank
    private String description;
    @NotBlank
    private Integer totalRooms;
    @NotBlank
    private Integer availableRooms;
    @NotBlank
    private String location;
}
