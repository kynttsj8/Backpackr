package com.backpackr.backend.repositories;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.backpackr.backend.entities.Expense;

@Repository
public interface ExpenseRepository extends JpaRepository<Expense, UUID> {
    // Get all expenses in a specific trip
    List<Expense> findByTripId(UUID tripId);
}
