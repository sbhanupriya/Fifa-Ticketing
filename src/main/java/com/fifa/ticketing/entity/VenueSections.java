package com.fifa.ticketing.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Builder
@Data
@NoArgsConstructor
@AllArgsConstructor
public class VenueSections {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer sectionId;
    private int sectionNumber;
    private String sectionKey;
    private int seatsCount;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "venueId")
    @JsonIgnore
    private Venue venue;
}
