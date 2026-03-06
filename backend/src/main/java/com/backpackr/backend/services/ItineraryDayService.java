package com.backpackr.backend.services;

import org.springframework.stereotype.Service;
import com.backpackr.backend.entities.ItineraryDay;
import com.backpackr.backend.repositories.ItineraryDayRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ItineraryDayService {
    private final ItineraryDayRepository itineraryDayRepository;

    public ItineraryDay createItineraryDay(ItineraryDay itineraryDay){
        return itineraryDayRepository.save(itineraryDay);
    }
}
