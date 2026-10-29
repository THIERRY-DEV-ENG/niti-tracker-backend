package rw.auca.niti_tracker.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import rw.auca.niti_tracker.entity.Venue;
import rw.auca.niti_tracker.service.VenueService;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/api/venues")
public class VenueController {

    private final VenueService venueService;

    public VenueController(VenueService venueService) {
        this.venueService = venueService;
    }

    @PostMapping("/save")
    public ResponseEntity<String> saveVenue(@RequestBody Venue venue) {
        String message = venueService.saveVenue(venue);
        return new ResponseEntity<>(message, HttpStatus.CREATED);
    }

    @GetMapping("/all")
    public ResponseEntity<List<Venue>> getAllVenues() {
        return ResponseEntity.ok(venueService.getAllVenues());
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getVenueById(@PathVariable UUID id) {
        Optional<Venue> venue = venueService.getVenueById(id);
        if (venue.isPresent()) {
            return ResponseEntity.ok(venue.get());
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("The venue with that id does not exist");
        }
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<String> updateVenue(@PathVariable UUID id, @RequestBody Venue venue) {
        String message = venueService.updateVenue(id, venue);
        if (message.equals("Venue updated successfully")) {
            return ResponseEntity.ok(message);
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(message);
        }
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteVenue(@PathVariable UUID id) {
        String message = venueService.deleteVenue(id);
        if (message.equals("Venue deleted successfully")) {
            return ResponseEntity.ok(message);
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(message);
        }
    }

    @GetMapping("/free")
    public ResponseEntity<List<Venue>> getFreeVenues() {
        return ResponseEntity.ok(venueService.getFreeVenues());
    }
}
