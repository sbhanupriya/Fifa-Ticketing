package com.fifa.ticketing.dto;

import java.time.OffsetDateTime;
import com.fifa.ticketing.enums.EventType;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CreateEventRequest {
    @NotBlank(message = "Event name is required")
    @Size(max = 100, message = "Event name must not exceed 100 characters")
    private String eventName;
    
    @Positive(message = "Venue ID must be positive")
    private int venueId;
    
    @NotNull(message = "Event start time is required")
    private OffsetDateTime eventStart;
    
    @NotNull(message = "Event end time is required")
    private OffsetDateTime eventEnd;
    
    @Size(max = 50, message = "Artist name must not exceed 50 characters")
    private String artist;
    
    @NotNull(message = "Event type is required")
    private EventType eventType;
}
