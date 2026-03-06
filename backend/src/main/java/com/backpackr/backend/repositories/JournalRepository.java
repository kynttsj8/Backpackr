package com.backpackr.backend.repositories;

import com.backpackr.backend.entities.Journal;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.UUID;

@Repository
public interface JournalRepository extends JpaRepository<Journal, UUID> {}