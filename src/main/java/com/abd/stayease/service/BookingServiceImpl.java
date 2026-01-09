package com.abd.stayease.service;

import com.abd.stayease.dto.BookingRequest;
import com.abd.stayease.dto.BookingResponse;
import com.abd.stayease.entity.Booking;
import com.abd.stayease.entity.Hotel;
import com.abd.stayease.entity.User;
import com.abd.stayease.enums.Role;
import com.abd.stayease.enums.Status;
import com.abd.stayease.exception.*;
import com.abd.stayease.repository.BookingRepository;
import com.abd.stayease.repository.HotelRepository;
import com.abd.stayease.repository.UserRepository;
import jakarta.transaction.Transactional;
import org.modelmapper.ModelMapper;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;

@Service
public class BookingServiceImpl implements IBookingService {
    private UserRepository userRepository;
    private HotelRepository hotelRepository;
    private BookingRepository bookingRepository;
    private ModelMapper modelMapper;

    public BookingServiceImpl(UserRepository userRepository, HotelRepository hotelRepository,
                              BookingRepository bookingRepository, ModelMapper modelMapper) {
        this.userRepository = userRepository;
        this.hotelRepository = hotelRepository;
        this.bookingRepository = bookingRepository;
        this.modelMapper = modelMapper;
    }

    @Override
    @Transactional
    public BookingResponse bookARoom(String email, Long hotelId, BookingRequest bookingRequest) {
        // Check if user exists!
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new UserNotFoundException(email));

        // Check if hotel exists!
        Hotel hotel = hotelRepository.findById(hotelId)
                .orElseThrow(() -> new HotelDoesNotExistException(hotelId));

        // Check if startDate < endDate
        int numberOfDays = (int)ChronoUnit.DAYS.between(bookingRequest.getStartDate(),
                bookingRequest.getEndDate());

        if(numberOfDays <= 0)
            throw new EndDateBeforeStartDateException();

        // Check if room is available
        if(hotel.getAvailableRooms() <= 0)
            throw new RoomNotAvailableException();

        // Create a new booking
        Booking booking = modelMapper.map(bookingRequest, Booking.class);
        booking.setHotel(hotel);
        booking.setUser(user);
        booking.setStatus(Status.ACTIVE);
        booking.setNumberOfDays(numberOfDays);
        booking.setBookingDate(LocalDateTime.now());

        // Save Booking
        Booking savedBooking = bookingRepository.save(booking);

        // Reduce Number of available rooms
        hotel.setAvailableRooms(hotel.getAvailableRooms() - 1);
        hotelRepository.save(hotel);

        // Create a Booking Response
        BookingResponse bookingResponse = modelMapper.map(savedBooking, BookingResponse.class);
        bookingResponse.setUserId(userId);
        bookingResponse.setHotelId(hotelId);

        return bookingResponse;
    }

    @Override
    @Transactional
    public void cancelARoom(Long bookingId) {
        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new NoBookingFoundException(bookingId));

        if(booking.getStatus() == Status.CANCELLED)
            throw new BookingAlreadyCancelledException(bookingId);

        if (booking.getUser().getRole() != Role.HOTEL_MANAGER) {
            throw new AccessDeniedException("Only hotel managers can cancel bookings");
        }


        booking.setStatus(Status.CANCELLED);

        Hotel hotel = hotelRepository.findById(booking.getHotel().getId())
                .orElseThrow(() -> new HotelDoesNotExistException(booking.getHotel().getId()));

        hotel.setAvailableRooms(hotel.getAvailableRooms() + 1);
        hotelRepository.save(hotel);

        bookingRepository.save(booking);
    }
}
