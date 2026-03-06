package com.backpackr.backend.services;

import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.backpackr.backend.dtos.TripDetailDTO;
import com.backpackr.backend.entities.Destination;
import com.backpackr.backend.entities.ItineraryDay;
import com.backpackr.backend.entities.Trip;
import com.backpackr.backend.entities.TripMember;
import com.backpackr.backend.repositories.DestinationRepository;
import com.backpackr.backend.repositories.ItineraryDayRepository;
import com.backpackr.backend.repositories.TripMemberRepository;
import com.backpackr.backend.repositories.TripRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class TripService {
    private final TripRepository tripRepository;
    private final TripMemberRepository tripMemberRepository;
    private final ItineraryDayRepository itineraryDayRepository;
    private final DestinationRepository destinationRepository;

    public List<Trip> getAllTrips(){
        return tripRepository.findAll();
    }

    public Trip createTrip(Trip trip){
        Trip savedTrip = tripRepository.save(trip);

        TripMember ownerMember = TripMember.builder()
            .trip(savedTrip)
            .user(savedTrip.getOwner())
            .role("OWNER")
            .build();

        tripMemberRepository.save(ownerMember);
        
        return tripRepository.save(trip);
    }

    // Retrieve detail of a trip
    public TripDetailDTO getTripDetails(UUID tripId){
        Trip trip = tripRepository.findById(tripId)
            .orElseThrow(() -> new RuntimeException("Trip is not found!"));

        List<TripMember> members = tripMemberRepository.findByTripId(tripId);

        List<TripDetailDTO.MemberInfo> memberInfos = members.stream()
            .map(m -> TripDetailDTO.MemberInfo.builder()
                .username(m.getUser().getUsername())
                .role(m.getRole())
                .build())
            .toList();

        List<ItineraryDay> days = itineraryDayRepository.findByTripIdOrderByItineraryDateAsc(tripId);

        List<TripDetailDTO.ItineraryDayInfo> itineraryInfos = days.stream().map(day -> {
            List<Destination> destinations = destinationRepository.findByItineraryDayIdOrderByVisitTimeAsc(day.getId());

            List<TripDetailDTO.DestinationInfo> destInfos = destinations.stream().map(dest ->
                TripDetailDTO.DestinationInfo.builder()
                    .id(dest.getId())
                    .locationName(dest.getLocationName())
                    .visiTime(dest.getVisitTime())
                    .build()
            ).toList();

            return TripDetailDTO.ItineraryDayInfo.builder()
                .id(day.getId())
                .itineraryDate(day.getItineraryDate())
                .description(day.getDescription())
                .destinations(destInfos)
                .build();
        }).toList();
        
        return TripDetailDTO.builder()
                .id(trip.getId())
                .title(trip.getTitle())
                .startDate(trip.getStartDate())
                .endDate(trip.getEndDate())
                .estimatedBudget(trip.getEstimatedBudget())
                .ownerName(trip.getOwner().getUsername())
                .members(memberInfos)
                .itinerary(itineraryInfos)
                .build();
    }
}
