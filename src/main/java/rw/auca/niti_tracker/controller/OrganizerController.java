package rw.auca.niti_tracker.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import rw.auca.niti_tracker.entity.Organizer;
import rw.auca.niti_tracker.service.OrganizerService;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/api/organizers")
public class OrganizerController {

    private final OrganizerService organizerService;

    public OrganizerController(OrganizerService organizerService) {
        this.organizerService = organizerService;
    }

    @PostMapping("/save")
    public ResponseEntity<String> saveOrganizer(@RequestBody Organizer organizer) {
        String message = organizerService.saveOrganizer(organizer);
        return new ResponseEntity<>(message, HttpStatus.CREATED);
    }

    @GetMapping("/all")
    public ResponseEntity<List<Organizer>> getAllOrganizers() {
        return ResponseEntity.ok(organizerService.getAllOrganizers());
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getOrganizerById(@PathVariable UUID id) {
        Optional<Organizer> organizer = organizerService.getOrganizerById(id);
        if (organizer.isPresent()) {
            return ResponseEntity.ok(organizer.get());
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("The organizer with that id does not exist");
        }
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<String> updateOrganizer(@PathVariable UUID id, @RequestBody Organizer organizer) {
        String message = organizerService.updateOrganizer(id, organizer);
        if (message.equals("Organizer updated successfully")) {
            return ResponseEntity.ok(message);
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(message);
        }
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteOrganizer(@PathVariable UUID id) {
        String message = organizerService.deleteOrganizer(id);
        if (message.equals("Organizer deleted successfully")) {
            return ResponseEntity.ok(message);
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(message);
        }
    }
    @GetMapping("/by-course")
    public ResponseEntity<List<Organizer>> getOrganizersByCourse(@RequestParam String name) {
        return ResponseEntity.ok(organizerService.getOrganizersByCourse(name));
    }

    @PutMapping("/{organizerId}/courses/{courseId}")
    public ResponseEntity<String> addCourse(@PathVariable UUID organizerId, @PathVariable UUID courseId) {
        String message = organizerService.addCourse(organizerId, courseId);
        if (message.equals("Course added to the organizer")) {
            return ResponseEntity.ok(message);
        } else if (message.equals("The organizer already has that course")) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body(message);
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(message);
        }
    }

    @PatchMapping("/{organizerId}/venue")
    public ResponseEntity<String> moveVenue(@PathVariable UUID organizerId, @RequestParam int roomNumber) {
        String message = organizerService.moveVenue(organizerId, roomNumber);
        if (message.equals("Venue changed successfully")) {
            return ResponseEntity.ok(message);
        } else if (message.equals("That venue is taken by another organizer")) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body(message);
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(message);
        }
    }
}
