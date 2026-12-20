package com.prod.travelu.service;



import com.prod.travelu.repo.DestinationRepository;
import com.prod.travelu.entity.Destination;

import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Service;

import java.util.*;
@Service
public class DestinationService {

	private final DestinationRepository destinationRepository;
	
	public  DestinationService(DestinationRepository destinationRepository)
	{
		this.destinationRepository=destinationRepository;
		
	}
	public List<Destination> getAllDestinations()
	{
		return destinationRepository.findAll();
	}
	public Destination getDestinationById(Long id) {
        // findById returns an Optional<Destination> - it might be empty if
        return destinationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Destination not found with id: " + id));
    }
	public Destination createDestination(Destination destination) {
        // This is exactly where a future business rule would go, e.g.:
		 if (destinationRepository.existsByName(destination.getName())) {
		             throw new RuntimeException("Destination already exists");
		         }
        return destinationRepository.save(destination);
    }
 
    public void deleteDestination(Long id) {
        destinationRepository.deleteById(id);
    }
	
}
