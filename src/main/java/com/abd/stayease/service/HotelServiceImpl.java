package com.abd.stayease.service;

import com.abd.stayease.dto.HotelRequest;
import com.abd.stayease.dto.HotelResponse;
import com.abd.stayease.entity.Hotel;
import com.abd.stayease.exception.HotelDoesNotExistException;
import com.abd.stayease.repository.HotelRepository;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class HotelServiceImpl implements IHotelService {
    private HotelRepository hotelRepository;
    private ModelMapper modelMapper;

    public HotelServiceImpl(HotelRepository hotelRepository, ModelMapper modelMapper) {
        this.hotelRepository = hotelRepository;
        this.modelMapper = modelMapper;
    }

    @Override
    public HotelResponse findById(Long id) {
        Hotel hotel = hotelRepository.findById(id)
                .orElseThrow(() -> new HotelDoesNotExistException(id));

        return modelMapper.map(hotel, HotelResponse.class);
    }

    @Override
    public List<HotelResponse> findAllHotels() {
        List<Hotel> hotelResponses = hotelRepository.findAll();
        return hotelResponses.stream()
                .map(hotel -> modelMapper.map(hotel, HotelResponse.class))
                .toList();
    }

    @Override
    public HotelResponse createHotel(HotelRequest hotelRequest) {
        Hotel hotel = modelMapper.map(hotelRequest, Hotel.class);
        Hotel savedHotel = hotelRepository.save(hotel);
        return modelMapper.map(savedHotel, HotelResponse.class);
    }

    @Override
    public HotelResponse updateHotel(Long id, HotelRequest hotelRequest) {
        Hotel hotel = hotelRepository.findById(id)
                .orElseThrow(() -> new HotelDoesNotExistException(id));

        hotel.setHotelName(hotelRequest.getHotelName());
        hotel.setLocation(hotelRequest.getLocation());
        hotel.setDescription(hotelRequest.getDescription());
        hotel.setAvailableRooms(hotelRequest.getAvailableRooms());
        hotel.setTotalRooms(hotelRequest.getTotalRooms());

        Hotel savedHotel = hotelRepository.save(hotel);

        return modelMapper.map(savedHotel, HotelResponse.class);
    }

    @Override
    public void deleteHotel(Long id) {
        Hotel hotel = hotelRepository.findById(id)
                .orElseThrow(() -> new HotelDoesNotExistException(id));

        hotelRepository.delete(hotel);
    }
}
