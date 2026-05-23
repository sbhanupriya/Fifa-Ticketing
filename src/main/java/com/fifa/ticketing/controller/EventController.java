package com.fifa.ticketing.controller;

import com.fifa.ticketing.dto.CreateEventRequest;
import com.fifa.ticketing.entity.Event;
import com.fifa.ticketing.service.EventService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/events")
public class EventController {

    @Autowired
    private EventService eventService;

    @PostMapping
    public ResponseEntity<Event> createEvent(@Valid @RequestBody CreateEventRequest request) {
        Event createdEvent = eventService.createEvent(request);
        return ResponseEntity.ok(createdEvent);
    }
}
