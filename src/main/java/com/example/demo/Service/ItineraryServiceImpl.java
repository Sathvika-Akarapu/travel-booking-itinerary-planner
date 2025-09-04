package com.example.demo.Service;

import com.example.demo.Entity.Itinerary;
import com.example.demo.Repo.ItineraryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ItineraryServiceImpl implements ItineraryService {

    @Autowired
    private ItineraryRepository itineraryRepository;

    @Override
    public List<Itinerary> getAllItineraries() {
        return itineraryRepository.findAll();
    }

    @Override
    public Itinerary getItineraryById(Long id) {
        Optional<Itinerary> optionalItinerary = itineraryRepository.findById(id);
        return optionalItinerary.orElse(null);
    }

    @Override
    public List<Itinerary> getItinerariesByBookingId(Long bookingId) {
        return itineraryRepository.findByBookingId(bookingId);
    }

    @Override
    public Itinerary saveItinerary(Itinerary itinerary) {
        return itineraryRepository.save(itinerary);
    }

    @Override
    public Itinerary updateItinerary(Long id, Itinerary itinerary) {
        Optional<Itinerary> optionalItinerary = itineraryRepository.findById(id);
        if (optionalItinerary.isPresent()) {
            Itinerary existing = optionalItinerary.get();
            existing.setBooking(itinerary.getBooking());   // set Booking object
            existing.setDate(itinerary.getDate());
            existing.setActivities(itinerary.getActivities());
            return itineraryRepository.save(existing);
        }
        return null;
    }

    @Override
    public void deleteItinerary(Long id) {
        itineraryRepository.deleteById(id);
    }
}
