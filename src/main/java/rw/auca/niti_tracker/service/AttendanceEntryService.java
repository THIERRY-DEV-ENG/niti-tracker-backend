package rw.auca.niti_tracker.service;

import org.springframework.stereotype.Service;
import rw.auca.niti_tracker.entity.AttendanceEntry;
import rw.auca.niti_tracker.entity.Session;
import rw.auca.niti_tracker.repository.AttendanceEntryRepository;
import rw.auca.niti_tracker.repository.SessionRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class AttendanceEntryService {

    private final AttendanceEntryRepository attendanceEntryRepository;
    private final SessionRepository sessionRepository;

    public AttendanceEntryService(AttendanceEntryRepository attendanceEntryRepository,SessionRepository sessionRepository){
        this.attendanceEntryRepository = attendanceEntryRepository;
        this.sessionRepository = sessionRepository;
    }

    public String saveAttendanceEntry(AttendanceEntry entry) {
        if (entry.getSession() != null && entry.getSession().getId() != null) {
            Optional<Session> sessionOpt = sessionRepository.findById(entry.getSession().getId());
            if (sessionOpt.isEmpty()) {
                return "The session with that id does not exist";
            }
            entry.setSession(sessionOpt.get());
        }
        attendanceEntryRepository.save(entry);
        return "Attendance entry saved successfully";
    }

    public List<AttendanceEntry> getAllAttendanceEntries() {
        return attendanceEntryRepository.findAll();
    }

    public Optional<AttendanceEntry> getAttendanceEntryById(UUID id) {
        return attendanceEntryRepository.findById(id);
    }

    public List<AttendanceEntry> getEntriesBySession(UUID sessionId) {
        return attendanceEntryRepository.findBySessionId(sessionId);
    }

    public String deleteAttendanceEntry(UUID id) {
        Optional<AttendanceEntry> existing = attendanceEntryRepository.findById(id);
        if (existing.isEmpty()) {
            return "The attendance entry with that id does not exist";
        }
        attendanceEntryRepository.delete(existing.get());
        return "Attendance entry deleted successfully";
    }
}

