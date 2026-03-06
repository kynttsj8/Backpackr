package com.backpackr.backend.services;

import org.springframework.stereotype.Service;

import com.backpackr.backend.entities.Destination;
import com.backpackr.backend.repositories.DestinationRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class DestinationService {
    private final DestinationRepository destinationRepository;

    public Destination createDestination(Destination destination){
        return destinationRepository.save(destination);
    }
}
