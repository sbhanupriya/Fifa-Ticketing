package com.fifa.ticketing.controller;

import com.fifa.ticketing.dto.CreateVenueRequest;
import com.fifa.ticketing.entity.Venue;
import com.fifa.ticketing.service.VenueService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/venues")
public class VenueController {

    @Autowired
    private VenueService venueService;

    @PostMapping
    public ResponseEntity<Venue> createVenue(@Valid @RequestBody CreateVenueRequest request) {
        Venue createdVenue = venueService.createVenue(request);
        return ResponseEntity.ok(createdVenue);
    }
}
