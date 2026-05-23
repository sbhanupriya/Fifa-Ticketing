package com.fifa.ticketing.dto;

import com.fifa.ticketing.enums.VenueType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.validation.constraints.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CreateVenueRequest {
    @NotBlank(message = "Venue name is required")
    @Size(max = 100, message = "Venue name must not exceed 100 characters")
    private String venueName;
    
    @NotBlank(message = "Venue address is required")
    @Size(max = 200, message = "Venue address must not exceed 200 characters")
    private String venueAddress;
    
    @Positive(message = "Venue capacity must be positive")
    @Max(value = 100000, message = "Venue capacity must not exceed 100000")
    private int venueCapacity;

    @NotBlank(message = "Venue city is required")
    private String venueCity;

    @NotNull(message = "Venue type is required")
    private VenueType venueType;

    @NotNull(message = "Place Id is required")
    private String placeId;

    @NotNull(message = "Section count is required")
    private int sectionCount;
    @NotNull(message = "Seats count is required")
    private int seatsCount;
}
