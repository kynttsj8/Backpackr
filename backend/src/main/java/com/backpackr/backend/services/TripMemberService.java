package com.backpackr.backend.services;

import org.springframework.stereotype.Service;

import com.backpackr.backend.entities.TripMember;
import com.backpackr.backend.repositories.TripMemberRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class TripMemberService {
    private final TripMemberRepository tripMemberRepository;

    public TripMember addMemberToTrip(TripMember tripMember){
        return tripMemberRepository.save(tripMember);
    }
}
