package com.fifa.ticketing.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fifa.ticketing.enums.VenueType;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Table(
        uniqueConstraints = {
                @UniqueConstraint(
                        name = "uk_venue_place_id",
                        columnNames = "placeId"
                )
        }
)
public class Venue {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int venueId;
    private String venueName;
    private String venueAddress;
    private String venueCity;
    private int venueCapacity;
    @Enumerated(EnumType.STRING)
    private VenueType venueType;
    private String placeId;
    @OneToMany(mappedBy = "venue", cascade = CascadeType.ALL, fetch =FetchType.LAZY)
    private List<VenueSections> sections;
    @OneToMany(mappedBy = "venue", fetch =FetchType.LAZY)
    @JsonIgnore
    private List<Event> eventList;
}
