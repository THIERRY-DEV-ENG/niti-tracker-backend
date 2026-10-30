package rw.auca.niti_tracker.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import rw.auca.niti_tracker.entity.AttendanceEntry;
import rw.auca.niti_tracker.service.AttendanceEntryService;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/api/attendance-entries")
public class AttendanceEntryController {

    private final AttendanceEntryService attendanceEntryService;

    public AttendanceEntryController(AttendanceEntryService attendanceEntryService) {
        this.attendanceEntryService = attendanceEntryService;
    }

    @PostMapping("/save")
    public ResponseEntity<String> saveAttendanceEntry(@RequestParam UUID sessionId, @RequestBody AttendanceEntry entry) {
        String message = attendanceEntryService.saveAttendanceEntry(sessionId, entry);
        if (message.equals("Attendance entry saved successfully")) {
            return new ResponseEntity<>(message, HttpStatus.CREATED);
        } else if (message.equals("Attendance entries are only for CLOSED sessions")) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(message);
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(message);
        }
    }

    @GetMapping("/all")
    public ResponseEntity<List<AttendanceEntry>> getAllAttendanceEntries() {
        return ResponseEntity.ok(attendanceEntryService.getAllAttendanceEntries());
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getAttendanceEntryById(@PathVariable UUID id) {
        Optional<AttendanceEntry> entry = attendanceEntryService.getAttendanceEntryById(id);
        if (entry.isPresent()) {
            return ResponseEntity.ok(entry.get());
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("The attendance entry with that id does not exist");
        }
    }

    @GetMapping("/by-session/{sessionId}")
    public ResponseEntity<List<AttendanceEntry>> getEntriesBySession(@PathVariable UUID sessionId) {
        return ResponseEntity.ok(attendanceEntryService.getEntriesBySession(sessionId));
    }

    @GetMapping("/member-group/{groupCode}")
    public ResponseEntity<List<AttendanceEntry>> getAttendanceHistoryByMemberGroup(@PathVariable String groupCode) {
        return ResponseEntity.ok(attendanceEntryService.getAttendanceHistoryByMemberGroup(groupCode));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteAttendanceEntry(@PathVariable UUID id) {
        String message = attendanceEntryService.deleteAttendanceEntry(id);
        if (message.equals("Attendance entry deleted successfully")) {
            return ResponseEntity.ok(message);
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(message);
        }
    }
}

