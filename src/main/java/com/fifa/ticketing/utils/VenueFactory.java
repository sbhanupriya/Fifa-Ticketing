package com.fifa.ticketing.utils;

import com.fifa.ticketing.dto.CreateVenueRequest;
import com.fifa.ticketing.entity.Venue;
import com.fifa.ticketing.entity.VenueSections;

import java.util.ArrayList;
import java.util.List;

public class VenueFactory {
    public static Venue createVenue(CreateVenueRequest createVenueRequest){

        Venue venue = Venue.builder()
                .venueType(createVenueRequest.getVenueType())
                .venueCapacity(createVenueRequest.getVenueCapacity())
                .venueName(createVenueRequest.getVenueName())
                .venueAddress(createVenueRequest.getVenueAddress())
                .venueCity(createVenueRequest.getVenueCity())
                .placeId(createVenueRequest.getPlaceId())
                .build();

        List<VenueSections> venueSectionsList = new ArrayList<>(createVenueRequest.getSectionCount());

        for(int i=1;i<=createVenueRequest.getSectionCount();i++){
            VenueSections venueSections = VenueSections.builder()
                    .sectionNumber(i)
                    .seatsCount(createVenueRequest.getSeatsCount())
                    .venue(venue)
                    .sectionKey(generateSectionKey(i))
                    .build();
            venueSectionsList.add(venueSections);
        }

        venue.setSections(venueSectionsList);

        return venue;
    }

    private static String generateSectionKey(int sectionNumber){

        StringBuilder sectionKey = new StringBuilder();

        while(sectionNumber!=0){
            if(sectionNumber<26)
            sectionKey.append((char)(sectionNumber%26 +'a'));
            else
                sectionKey.append((char)(sectionNumber/26 + 'a'));

            sectionNumber = sectionNumber/26;
        }

        return sectionKey.toString();
    }
}
