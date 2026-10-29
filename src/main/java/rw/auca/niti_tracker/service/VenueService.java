package rw.auca.niti_tracker.service;

import org.springframework.stereotype.Service;
import rw.auca.niti_tracker.entity.Venue;
import rw.auca.niti_tracker.repository.VenueRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class VenueService {

    private final VenueRepository venueRepository;

    public VenueService(VenueRepository venueRepository) {
        this.venueRepository = venueRepository;
    }

    public String saveVenue(Venue venue) {
        venueRepository.save(venue);
        return "Venue saved successfully";
    }

    public List<Venue> getAllVenues() {
        return venueRepository.findAll();
    }

    public Optional<Venue> getVenueById(UUID id) {
        return venueRepository.findById(id);
    }

    public String updateVenue(UUID id, Venue updatedVenue) {
        Optional<Venue> existingVenueOpt = venueRepository.findById(id);
        if (existingVenueOpt.isEmpty()) {
            return "The venue with that id does not exist";
        }

        Venue existingVenue = existingVenueOpt.get();
        existingVenue.setRoomNumber(updatedVenue.getRoomNumber());
        existingVenue.setName(updatedVenue.getName());
        venueRepository.save(existingVenue);

        return "Venue updated successfully";
    }

    public String deleteVenue(UUID id) {
        Optional<Venue> existingVenueOpt = venueRepository.findById(id);
        if (existingVenueOpt.isEmpty()) {
            return "The venue with that id does not exist";
        }

        venueRepository.delete(existingVenueOpt.get());
        return "Venue deleted successfully";
    }

    public List<Venue> getFreeVenues() {
        return venueRepository.findFreeVenues();
    }
}
