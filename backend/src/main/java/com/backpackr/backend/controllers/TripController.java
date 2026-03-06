package com.backpackr.backend.controllers;

import java.util.List;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.backpackr.backend.dtos.TripDetailDTO;
import com.backpackr.backend.entities.Trip;
import com.backpackr.backend.services.TripService;

import lombok.RequiredArgsConstructor;


@RestController
@RequestMapping("/api/trips")
@RequiredArgsConstructor
public class TripController {
    private final TripService tripService;

    @GetMapping
    public ResponseEntity<List<Trip>> getAllTrips(){
        return ResponseEntity.ok(tripService.getAllTrips());
    }

    @PostMapping
    public ResponseEntity<Trip> createTrip(@RequestBody Trip trip){
        return ResponseEntity.status(HttpStatus.CREATED).body(tripService.createTrip(trip));
    }

    @GetMapping("/{id}")
    public ResponseEntity<TripDetailDTO> getTripById(@PathVariable UUID id) {
        return ResponseEntity.ok(tripService.getTripDetails(id));
    }
    
}
