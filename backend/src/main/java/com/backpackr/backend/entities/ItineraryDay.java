package com.backpackr.backend.entities;

import java.time.LocalDate;
import java.util.UUID;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "itinerary_days")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ItineraryDay {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    // this itinerary belongs to which trip
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "trip_id", nullable = false)
    private Trip trip;

    @Column(name = "itinerary_date")
    private LocalDate itineraryDate;

    @Column(columnDefinition = "TEXT" )
    private String description; 
}
