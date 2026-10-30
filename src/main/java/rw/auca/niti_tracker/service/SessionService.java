package rw.auca.niti_tracker.service;
import java.time.LocalDate;
import rw.auca.niti_tracker.entity.SessionStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import rw.auca.niti_tracker.entity.Session;
import rw.auca.niti_tracker.repository.AttendanceEntryRepository;
import rw.auca.niti_tracker.repository.MemberGroupRepository;
import rw.auca.niti_tracker.repository.OrganizerRepository;
import rw.auca.niti_tracker.repository.SessionRepository;


import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class SessionService {

    private final SessionRepository sessionRepository;
    private final MemberGroupRepository memberGroupRepository;
    private final OrganizerRepository organizerRepository;
    private final AttendanceEntryRepository attendanceEntryRepository;

    public SessionService(SessionRepository sessionRepository,
                          MemberGroupRepository memberGroupRepository,
                          OrganizerRepository organizerRepository,
                          AttendanceEntryRepository attendanceEntryRepository) {
        this.sessionRepository = sessionRepository;
        this.memberGroupRepository = memberGroupRepository;
        this.organizerRepository = organizerRepository;
        this.attendanceEntryRepository = attendanceEntryRepository;
    }

    public String saveSession(Session session) {
        if (session.getSessionDate() != null && session.getSessionDate().isBefore(LocalDate.now())) {
            return "Session date cannot be in the past";
        }
        if (session.getOrganizer() != null && session.getOrganizer().getId() != null && session.getSessionDate() != null) {
            boolean conflict = sessionRepository.existsByOrganizerIdAndSessionDateAndStatusNot(session.getOrganizer().getId(), session.getSessionDate(), SessionStatus.CALLED_OFF);
            if (conflict) {
                return "Organizer already runs a session on that date";
            }
        }
        session.setStatus(SessionStatus.PLANNED);
        if (session.getMemberGroup() != null && session.getMemberGroup().getId() != null) {
            memberGroupRepository.findById(session.getMemberGroup().getId()).ifPresent(session::setMemberGroup);
        }
        if (session.getOrganizer() != null && session.getOrganizer().getId() != null) {
            organizerRepository.findById(session.getOrganizer().getId()).ifPresent(session::setOrganizer);
        }
        sessionRepository.save(session);
        return "Session saved successfully";
    }

    public List<Session> getAllSessions() {
        return sessionRepository.findAll();
    }

    public Optional<Session> getSessionById(UUID id) {
        return sessionRepository.findById(id);
    }

    public String updateSession(UUID id, Session updatedSession) {
        Optional<Session> existingOpt = sessionRepository.findById(id);
        if (existingOpt.isEmpty()) {
            return "The session with that id does not exist";
        }

        Session existing = existingOpt.get();
        existing.setSessionDate(updatedSession.getSessionDate());
        existing.setTopic(updatedSession.getTopic());
        existing.setStartTime(updatedSession.getStartTime());

        if (updatedSession.getMemberGroup() != null && updatedSession.getMemberGroup().getId() != null) {
            memberGroupRepository.findById(updatedSession.getMemberGroup().getId()).ifPresent(existing::setMemberGroup);
        } else {
            existing.setMemberGroup(updatedSession.getMemberGroup());
        }

        if (updatedSession.getOrganizer() != null && updatedSession.getOrganizer().getId() != null) {
            organizerRepository.findById(updatedSession.getOrganizer().getId()).ifPresent(existing::setOrganizer);
        } else {
            existing.setOrganizer(updatedSession.getOrganizer());
        }

        sessionRepository.save(existing);
        return "Session updated successfully";
    }

    public String deleteSession(UUID id) {
        Optional<Session> existingOpt = sessionRepository.findById(id);
        if (existingOpt.isEmpty()) {
            return "The session with that id does not exist";
        }

        Session session = existingOpt.get();
        if (attendanceEntryRepository.existsBySession(session)) {
            return "That session has attendance entries, delete them first";
        }

        sessionRepository.delete(session);
        return "Session deleted successfully";
    }

public List<Session> getSessionsByStatus(SessionStatus status) {
        return sessionRepository.findByStatusOrderBySessionDateAsc(status);
    }
    


public List<Session> getSessionsBetween(LocalDate start, LocalDate end) {
        return sessionRepository.findBySessionDateBetweenOrderBySessionDateAsc(start, end);
    }

    public String changeStatus(UUID id, SessionStatus newStatus) {
        Optional<Session> existingOpt = sessionRepository.findById(id);
        if (existingOpt.isEmpty()) {
            return "The session with that id does not exist";
        }

        Session session = existingOpt.get();
        SessionStatus current = session.getStatus();

        if (current == SessionStatus.PLANNED && (newStatus == SessionStatus.OPEN || newStatus == SessionStatus.CALLED_OFF)) {
            session.setStatus(newStatus);
            sessionRepository.save(session);
            return "Session status updated successfully";
        }

        if (current == SessionStatus.OPEN && (newStatus == SessionStatus.CLOSED || newStatus == SessionStatus.CALLED_OFF)) {
            session.setStatus(newStatus);
            sessionRepository.save(session);
            return "Session status updated successfully";
        }

        return "Cannot change status from " + current + " to " + newStatus;
    }

    public List<Object[]> getSessionStatsByStatus() {
        return sessionRepository.countSessionsByStatus();
    }

    @Transactional
    public String cancelOrganizerSessionsOnDate(UUID organizerId, LocalDate date) {
        int count = sessionRepository.cancelSessionsOnDate(organizerId, date);
        return count + " sessions cancelled";
    }

}
