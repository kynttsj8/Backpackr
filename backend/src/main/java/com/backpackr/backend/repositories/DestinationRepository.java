package com.backpackr.backend.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.backpackr.backend.entities.Destination;

import java.util.List;
import java.util.UUID;

@Repository
public interface DestinationRepository extends JpaRepository<Destination, UUID> {
    // Retrieve all destination in 1 day, in time order
    List<Destination> findByItineraryDayIdOrderByVisitTimeAsc(UUID itineraryDayId);
}