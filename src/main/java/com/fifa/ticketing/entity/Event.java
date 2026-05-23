package com.fifa.ticketing.entity;

import java.time.OffsetDateTime;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fifa.ticketing.enums.EventType;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Table(
        indexes = {
                @Index(
                        name = "idx_venue_id",
                        columnList = "venueId"
                ),
                @Index(
                        name = "idx_event_name",
                        columnList = "eventName"
                )
        }
)
public class Event {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int eventId;
    private String eventName;
    @ManyToOne(fetch =FetchType.LAZY )
    @JoinColumn(name = "venueId")
    @JsonIgnore
    private Venue venue;
    private OffsetDateTime eventStart;
    private OffsetDateTime eventEnd;
    private String artist;
    @Enumerated(EnumType.STRING)
    private EventType eventType;
    @OneToMany(mappedBy = "event", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<EventSections> eventSectionsList;
}
