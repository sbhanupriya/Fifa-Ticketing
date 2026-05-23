package com.fifa.ticketing.service;

import com.fifa.ticketing.dto.CreateVenueRequest;
import com.fifa.ticketing.entity.Venue;
import com.fifa.ticketing.repository.VenueRepository;
import com.fifa.ticketing.utils.VenueFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class VenueService {
    @Autowired
    private VenueRepository venueRepository;

    public Venue createVenue(CreateVenueRequest createVenueRequest){

        Optional<Venue> venue = venueRepository.findByPlaceId(createVenueRequest.getPlaceId());

        Venue newVenue;

        if(venue.isPresent()) {
            newVenue  = venue.get();
            newVenue.setVenueCapacity(createVenueRequest.getVenueCapacity());
            newVenue.setVenueAddress(createVenueRequest.getVenueAddress());
            newVenue.setVenueType(createVenueRequest.getVenueType());
            newVenue.setVenueName(createVenueRequest.getVenueName());
            newVenue.setVenueCity(createVenueRequest.getVenueCity());
        } else {
            newVenue = VenueFactory.createVenue(createVenueRequest);
        }

        venueRepository.save(newVenue);

        return newVenue;
    }

    public Venue getVenue(int venueId){
        return venueRepository.findById(venueId).orElse(null);
    }
}
