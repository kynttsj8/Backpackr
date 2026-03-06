package com.backpackr.backend.controllers;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.backpackr.backend.entities.ItineraryDay;
import com.backpackr.backend.services.ItineraryDayService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/itinerary-days")
@RequiredArgsConstructor
public class ItineraryDayController {
    private final ItineraryDayService itineraryDayService;

    @PostMapping
    public ResponseEntity<ItineraryDay> createItineraryDay(@RequestBody ItineraryDay itineraryDay){
        return ResponseEntity.status(HttpStatus.CREATED).body(itineraryDayService.createItineraryDay(itineraryDay));
    }
}
