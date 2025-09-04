package com.example.demo.Service;

import com.example.demo.Entity.Booking;
import com.example.demo.Repo.BookingRepository;
import com.example.demo.Service.BookingServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookingServiceImpl implements BookingService {

    @Autowired
    private BookingRepository bookingRepository;

    @Override
    public List<Booking> getAllBookings() {
        return bookingRepository.findAll();
    }

    @Override
    public Booking getBookingById(Long id) {
        return bookingRepository.findById(id).orElse(null);
    }

    @Override
    public void createBooking(Booking booking) {
        bookingRepository.save(booking);
    }

    @Override
    public void updateBooking(Long id, Booking booking) {
        Booking existing = bookingRepository.findById(id).orElse(null);
        if (existing != null) {
            existing.setBookingDate(booking.getBookingDate());
            existing.setTravelDate(booking.getTravelDate());
            existing.setNumberOfPeople(booking.getNumberOfPeople());
            existing.setStatus(booking.getStatus());
            existing.setDestination(booking.getDestination());
            existing.setUser(booking.getUser());
            bookingRepository.save(existing);
        }
    }

    @Override
    public void deleteBooking(Long id) {
        bookingRepository.deleteById(id);
    }

    @Override
    public List<Booking> getBookingsByUserId(Long userId) {
        return bookingRepository.findByUserId(userId);
    }
}
