package com.abd.stayease.dto;

import lombok.Data;

@Data
public class HotelResponse {
    private String hotelName;
    private String description;
    private Integer totalRooms;
    private Integer availableRooms;
    private String location;
}
