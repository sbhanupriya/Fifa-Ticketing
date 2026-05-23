package com.fifa.ticketing.utils;

import com.fifa.ticketing.dto.CreateEventRequest;
import com.fifa.ticketing.entity.Event;
import com.fifa.ticketing.entity.EventSections;
import com.fifa.ticketing.entity.Venue;
import com.fifa.ticketing.entity.VenueSections;

import java.util.ArrayList;
import java.util.List;

public class EventFactory {
    public static Event createEvent(CreateEventRequest request, Venue venue){

        Event event =  Event.builder()
                .eventName(request.getEventName())
                .venue(venue)
                .eventStart(request.getEventStart())
                .eventEnd(request.getEventEnd())
                .eventType(request.getEventType())
                .artist(request.getArtist())
                .build();

        List<VenueSections> venueSectionsList = venue.getSections();
        List<EventSections> eventSectionsList = new ArrayList<>(venueSectionsList.size());

        for(int i=0;i<venueSectionsList.size();i++){
            EventSections eventSections = EventSections.builder()
                    .venueSections(venueSectionsList.get(i))
                    .event(event)
                    .seatsAvailable(venueSectionsList.get(i).getSeatsCount())
                    .build();
            eventSectionsList.add(eventSections);
        }


        event.setEventSectionsList(eventSectionsList);
        return event;
    }
}
