package rw.auca.niti_tracker.repository;

import rw.auca.niti_tracker.entity.SessionStatus;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import rw.auca.niti_tracker.entity.Session;
import java.util.UUID;

@Repository
public interface SessionRepository extends JpaRepository<Session, UUID> {
    List<Session>findByStatusOrderBySessionDateAsc(SessionStatus status);
}
