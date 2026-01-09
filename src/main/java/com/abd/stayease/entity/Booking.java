package com.abd.stayease.entity;

import com.abd.stayease.enums.Status;
import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity(name = "bookings")
@Data
public class Booking {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    @ManyToOne
    @JoinColumn(name = "hotel_id")
    private Hotel hotel;

    @Enumerated(value = EnumType.STRING)
    private Status status;

    private LocalDateTime bookingDate;
    private LocalDate startDate;
    private LocalDate endDate;

    private Integer numberOfDays;
}
