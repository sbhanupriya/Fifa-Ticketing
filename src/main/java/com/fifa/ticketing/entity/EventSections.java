package com.fifa.ticketing.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Table(
        uniqueConstraints = {
        @UniqueConstraint(
                name = "uk_event_section_combination",
                columnNames = {"event_id", "section_id"}
        )
})
public class EventSections {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer eventSectionId;
    @JoinColumn(name = "section_id")
    @ManyToOne
    @JsonIgnore
    private VenueSections venueSections;
    @JsonIgnore
    @JoinColumn(name = "event_id")
    @ManyToOne(fetch = FetchType.LAZY)
    private Event event;
    private int seatsAvailable;
}
