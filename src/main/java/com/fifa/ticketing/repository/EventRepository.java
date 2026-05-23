package com.fifa.ticketing.repository;

import com.fifa.ticketing.entity.Event;
import com.fifa.ticketing.entity.Venue;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.OffsetDateTime;

@Repository
public interface EventRepository extends JpaRepository<Event, Integer> {
    @Query("SELECT count(*) from Event e where e.venue.id = :venueId and (e.eventStart<=:endDate and e.eventEnd>=:startDate)")
    int isOverlap(Integer venueId, OffsetDateTime startDate, OffsetDateTime endDate);
}
