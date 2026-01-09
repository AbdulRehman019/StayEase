package com.abd.stayease.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.util.HashSet;
import java.util.Set;

@Entity(name = "hotels")
@Getter
@Setter
public class Hotel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String hotelName;
    private String description;

    private Integer totalRooms;
    private Integer availableRooms;

    private String location;

    @OneToMany(
            mappedBy = "hotel",
            fetch = FetchType.LAZY
    )
    private Set<Booking> bookingSet = new HashSet<>();
}
