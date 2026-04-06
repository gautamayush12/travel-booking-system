package com.ayush.travel.service;

import org.springframework.stereotype.Service;

import com.ayush.travel.dto.BookingRequest;
import com.ayush.travel.entity.Booking;
import com.ayush.travel.repository.BookingRepository;
import com.ayush.travel.exception.ResourceNotFoundException;

import jakarta.transaction.Transactional;
import lombok.NonNull;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class BookingService {
    private final BookingRepository bookingRepository;
    public BookingService(BookingRepository bookingRepository){
        this.bookingRepository = bookingRepository;
    }
    @Transactional
    public Booking createBooking(BookingRequest request){
        log.info("Creating booking for user: {}", request.getUserName());
        Booking booking = new Booking();
        booking.setUsername(request.getUserName());
        booking.setSource(request.getSource());
        booking.setDestination(request.getDestination());
        booking.setPrice(request.getPrice());
        return bookingRepository.save(booking);
    }

    public Booking getById(@NonNull Long id){
        return bookingRepository.findById(id).orElseThrow(
            () -> new ResourceNotFoundException("Booking Not Found!")
        );
    }
    
}
