package com.backpackr.backend.dtos;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.UUID;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
@JsonPropertyOrder({"id", "title", "startDate", "endDate", "estimatedBudget", "ownerName", "members", "itinerary"})
public class TripDetailDTO {
    private UUID id;
    private String title;
    private LocalDate startDate;
    private LocalDate endDate;
    private BigDecimal estimatedBudget;
    private String ownerName;
    private List<MemberInfo> members;
    private List<ItineraryDayInfo> itinerary;

    @Data
    @Builder
    public static class MemberInfo {
        private String username;
        private String role;
    }

    @Data
    @Builder
    public static class ItineraryDayInfo {
        private UUID id;
        private LocalDate itineraryDate;
        private String description;
        private List<DestinationInfo> destinations;
    }

    @Data
    @Builder
    public static class DestinationInfo {
        private UUID id;
        private String locationName;
        private LocalTime visiTime;        
    }
}
