package rw.auca.niti_tracker.controller;
import java.time.LocalDate;
import rw.auca.niti_tracker.entity.SessionStatus;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import rw.auca.niti_tracker.entity.Session;
import rw.auca.niti_tracker.service.SessionService;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/api/sessions")
public class SessionController {

    private final SessionService sessionService;

    public SessionController(SessionService sessionService) {
        this.sessionService = sessionService;
    }

    @PostMapping("/save")
    public ResponseEntity<String> saveSession(@RequestBody Session session) {
        String message = sessionService.saveSession(session);
        if (message.equals("Session saved successfully")) {
            return new ResponseEntity<>(message, HttpStatus.CREATED);
        } else if (message.equals("Organizer already runs a session on that date")) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body(message);
        } else {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(message);
        }
    }

    @GetMapping("/all")
    public ResponseEntity<List<Session>> getAllSessions() {
        return ResponseEntity.ok(sessionService.getAllSessions());
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getSessionById(@PathVariable UUID id) {
        Optional<Session> session = sessionService.getSessionById(id);
        if (session.isPresent()) {
            return ResponseEntity.ok(session.get());
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("The session with that id does not exist");
        }
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<String> updateSession(@PathVariable UUID id, @RequestBody Session session) {
        String message = sessionService.updateSession(id, session);
        if (message.equals("Session updated successfully")) {
            return ResponseEntity.ok(message);
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(message);
        }
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteSession(@PathVariable UUID id) {
        String message = sessionService.deleteSession(id);
        if (message.equals("Session deleted successfully")) {
            return ResponseEntity.ok(message);
        } else if (message.equals("That session has attendance entries, delete them first")) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body(message);
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(message);
        }
    }
      @GetMapping("/by-status")
    public ResponseEntity<List<Session>> getSessionsByStatus(@RequestParam SessionStatus status) {
        return ResponseEntity.ok(sessionService.getSessionsByStatus(status));
    }

@GetMapping("/between")
public ResponseEntity<List<Session>> getSessionsBetween(@RequestParam String start, @RequestParam String end) {
LocalDate startDate = LocalDate.parse(start);
LocalDate endDate = LocalDate.parse(end);
return ResponseEntity.ok(sessionService.getSessionsBetween(startDate, endDate));
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<String> changeStatus(@PathVariable UUID id, @RequestParam SessionStatus status) {
        String message = sessionService.changeStatus(id, status);
        if (message.equals("Session status updated successfully")) {
            return ResponseEntity.ok(message);
        } else if (message.equals("The session with that id does not exist")) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(message);
        } else {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(message);
        }
    }

    @GetMapping("/stats/by-status")
    public ResponseEntity<List<Object[]>> getSessionStatsByStatus() {
        return ResponseEntity.ok(sessionService.getSessionStatsByStatus());
    }

    @PatchMapping("/cancel-day")
    public ResponseEntity<String> cancelDay(@RequestParam UUID organizerId, @RequestParam String date) {
        LocalDate sessionDate = LocalDate.parse(date);
        return ResponseEntity.ok(sessionService.cancelOrganizerSessionsOnDate(organizerId, sessionDate));
    }
}
