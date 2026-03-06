package com.backpackr.backend.controllers;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.backpackr.backend.entities.TripMember;
import com.backpackr.backend.services.TripMemberService;

import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequestMapping("/api/trip-members")
@RequiredArgsConstructor
public class TripMemberController {
    private final TripMemberService tripMemberService;

    @PostMapping
    public ResponseEntity<TripMember> addMember(@RequestBody TripMember tripMember) {
        return ResponseEntity.status(HttpStatus.CREATED).body(tripMemberService.addMemberToTrip(tripMember));
    }   
}
