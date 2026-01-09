package com.abd.stayease.service;

import com.abd.stayease.dto.HotelRequest;
import com.abd.stayease.dto.HotelResponse;
import com.abd.stayease.repository.HotelRepository;
import org.springframework.stereotype.Service;

import java.util.List;

public interface IHotelService {
    HotelResponse findById(Long id);
    List<HotelResponse> findAllHotels();
    HotelResponse createHotel(HotelRequest hotelRequest);
    HotelResponse updateHotel(Long id, HotelRequest hotelRequest);
    void deleteHotel(Long id);
}
