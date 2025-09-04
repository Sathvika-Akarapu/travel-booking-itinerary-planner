package com.example.demo.Service;

import com.example.demo.Entity.Destination;

import java.util.List;

public interface DestinationService {

    List<Destination> getAllDestinations();

    Destination getDestinationById(Long id);

    Destination saveDestination(Destination destination);

    Destination updateDestination(Long id, Destination destination);

    void deleteDestination(Long id);
}
