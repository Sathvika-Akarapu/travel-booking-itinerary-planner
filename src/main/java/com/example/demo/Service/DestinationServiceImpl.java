package com.example.demo.Service;

import com.example.demo.Entity.Destination;
import com.example.demo.Repo.DestinationRepository;
import com.example.demo.Service.DestinationServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DestinationServiceImpl implements DestinationService {

    @Autowired
    private DestinationRepository destinationRepository;

    @Override
    public List<Destination> getAllDestinations() {
        return destinationRepository.findAll();
    }

    @Override
    public Destination getDestinationById(Long id) {
        Optional<Destination> optionalDestination = destinationRepository.findById(id);
        return optionalDestination.orElse(null);
    }

    @Override
    public Destination saveDestination(Destination destination) {
        return destinationRepository.save(destination);
    }

    @Override
    public Destination updateDestination(Long id, Destination destination) {
        Optional<Destination> optionalDestination = destinationRepository.findById(id);
        if (optionalDestination.isPresent()) {
            Destination existing = optionalDestination.get();
            existing.setName(destination.getName());
            existing.setDescription(destination.getDescription());
            existing.setLocation(destination.getLocation());
            existing.setPrice(destination.getPrice());
            return destinationRepository.save(existing);
        }
        return null;
    }

    @Override
    public void deleteDestination(Long id) {
        destinationRepository.deleteById(id);
    }
}
