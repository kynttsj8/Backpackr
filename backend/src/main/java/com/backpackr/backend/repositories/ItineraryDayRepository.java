package com.backpackr.backend.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.backpackr.backend.entities.ItineraryDay;

import java.util.List;
import java.util.UUID;

@Repository
public interface ItineraryDayRepository extends JpaRepository<ItineraryDay, UUID>{
    List<ItineraryDay> findByTripIdOrderByItineraryDateAsc(UUID tripId);
}
