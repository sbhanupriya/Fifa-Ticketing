package com.fifa.ticketing.service;

import com.fifa.ticketing.dto.CreateEventRequest;
import com.fifa.ticketing.entity.Event;
import com.fifa.ticketing.entity.Venue;
import com.fifa.ticketing.repository.EventRepository;
import com.fifa.ticketing.utils.EventFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class EventService {
    @Autowired
    private EventRepository eventRepository;
    @Autowired
    private VenueService venueService;

    public Event createEvent(CreateEventRequest request) {

        Venue venue = venueService.getVenue(request.getVenueId());

        int count = eventRepository.isOverlap(venue.getVenueId(), request.getEventStart(), request.getEventEnd());

        if(count>0){
            throw new RuntimeException("Overlap found");
        }
        Event  event = EventFactory.createEvent(request, venue);

        eventRepository.save(event);
        return event;
    }



}
