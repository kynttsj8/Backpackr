package com.backpackr.backend.repositories;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.backpackr.backend.entities.TripMember;

@Repository
public interface TripMemberRepository extends JpaRepository<TripMember, UUID> {

    List<TripMember> findByTripId(UUID tripId);
}