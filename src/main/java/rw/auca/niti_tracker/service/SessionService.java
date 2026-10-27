package rw.auca.niti_tracker.service;

import org.springframework.stereotype.Service;
import rw.auca.niti_tracker.entity.Session;
import rw.auca.niti_tracker.repository.SessionRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class SessionService {

    private final SessionRepository sessionRepository;

    public SessionService(SessionRepository sessionRepository) {
        this.sessionRepository = sessionRepository;
    }

    public String saveSession(Session session) {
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
        existing.setStatus(updatedSession.getStatus());
        existing.setTopic(updatedSession.getTopic());
        existing.setStartTime(updatedSession.getStartTime());
        existing.setMemberGroup(updatedSession.getMemberGroup());
        existing.setOrganizer(updatedSession.getOrganizer());
        sessionRepository.save(existing);

        return "Session updated successfully";
    }

    public String deleteSession(UUID id) {
        Optional<Session> existingOpt = sessionRepository.findById(id);
        if (existingOpt.isEmpty()) {
            return "The session with that id does not exist";
        }

        sessionRepository.delete(existingOpt.get());
        return "Session deleted successfully";
    }
}
