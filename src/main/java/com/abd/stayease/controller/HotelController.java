package com.abd.stayease.controller;

import com.abd.stayease.dto.HotelRequest;
import com.abd.stayease.dto.HotelResponse;
import com.abd.stayease.service.IHotelService;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/hotels")
public class HotelController {
    private final IHotelService hotelService;

    public HotelController(IHotelService hotelService) {
        this.hotelService = hotelService;
    }

    /* ========== PUBLIC ========== */

    @GetMapping
    public List<HotelResponse> getAllHotels() {
        return hotelService.findAllHotels();
    }

    @GetMapping("/{id}")
    public HotelResponse getHotelById(@PathVariable Long id) {
        return hotelService.findById(id);
    }

    /* ========== ADMIN ========== */

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping
    public HotelResponse createHotel(@RequestBody @Valid HotelRequest request) {
        return hotelService.createHotel(request);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public void deleteHotel(@PathVariable Long id) {
        hotelService.deleteHotel(id);
    }

    /* ========== HOTEL MANAGER ========== */

    @PreAuthorize("hasRole('HOTEL_MANAGER')")
    @PutMapping("/{id}")
    public HotelResponse updateHotel(
            @PathVariable Long id,
            @RequestBody @Valid HotelRequest request) {
        return hotelService.updateHotel(id, request);
    }
}
