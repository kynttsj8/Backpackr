package com.backpackr.backend.controllers;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.backpackr.backend.entities.Destination;
import com.backpackr.backend.services.DestinationService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/destinations")
@RequiredArgsConstructor
public class DestinationController {
    private final DestinationService destinationService;

    @PostMapping
    public ResponseEntity<Destination> createDestination(@RequestBody Destination destination){
        return ResponseEntity.status(HttpStatus.CREATED).body(destinationService.createDestination(destination));
    }
}
