package com.example.demo.Repo;

import com.example.demo.Entity.Itinerary;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ItineraryRepository extends JpaRepository<Itinerary, Long> {

    // Finds all itineraries related to a Booking by its id
    List<Itinerary> findByBookingId(Long bookingId);

}
