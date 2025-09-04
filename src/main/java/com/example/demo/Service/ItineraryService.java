package com.example.demo.Service;

import com.example.demo.Entity.Itinerary;
import java.util.List;

public interface ItineraryService {

    List<Itinerary> getAllItineraries();

    Itinerary getItineraryById(Long id);

    List<Itinerary> getItinerariesByBookingId(Long bookingId);

    Itinerary saveItinerary(Itinerary itinerary);

    Itinerary updateItinerary(Long id, Itinerary itinerary);

    void deleteItinerary(Long id);

}
