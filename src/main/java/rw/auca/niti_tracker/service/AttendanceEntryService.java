package rw.auca.niti_tracker.service;

import org.springframework.stereotype.Service;
import rw.auca.niti_tracker.entity.AttendanceEntry;
import rw.auca.niti_tracker.entity.Session;
import rw.auca.niti_tracker.entity.SessionStatus;
import rw.auca.niti_tracker.repository.AttendanceEntryRepository;
import rw.auca.niti_tracker.repository.SessionRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class AttendanceEntryService {

    private final AttendanceEntryRepository attendanceEntryRepository;
    private final SessionRepository sessionRepository;

    public AttendanceEntryService(AttendanceEntryRepository attendanceEntryRepository,
            SessionRepository sessionRepository) {
        this.attendanceEntryRepository = attendanceEntryRepository;
        this.sessionRepository = sessionRepository;
    }

    public String saveAttendanceEntry(UUID sessionId, AttendanceEntry entry) {
        Optional<Session> sessionOpt = sessionRepository.findById(sessionId);
        if (sessionOpt.isEmpty()) {
            return "The session with that id does not exist";
        }

        Session session = sessionOpt.get();
        if (session.getStatus() != SessionStatus.CLOSED) {
            return "Attendance entries are only for CLOSED sessions";
        }

        entry.setSession(session);
        entry.setRecordedDate(LocalDate.now());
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

    public List<AttendanceEntry> getAttendanceHistoryByMemberGroup(String groupCode) {
        return attendanceEntryRepository.findByMemberGroupCode(groupCode);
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
