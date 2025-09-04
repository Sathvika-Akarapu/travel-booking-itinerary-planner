package com.example.demo.Service;

import com.example.demo.Entity.Booking;

import java.util.List;

public interface BookingService {
    List<Booking> getAllBookings();
    Booking getBookingById(Long id);
    void createBooking(Booking booking);
    void updateBooking(Long id, Booking booking);
    void deleteBooking(Long id);
    List<Booking> getBookingsByUserId(Long userId);
}
