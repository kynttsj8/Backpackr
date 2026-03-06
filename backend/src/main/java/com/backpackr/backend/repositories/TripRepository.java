package com.backpackr.backend.repositories;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.backpackr.backend.entities.Trip;

@Repository
public interface TripRepository extends JpaRepository<Trip, UUID>{
    List<Trip> findByOwnerId(UUID ownerID);
}
