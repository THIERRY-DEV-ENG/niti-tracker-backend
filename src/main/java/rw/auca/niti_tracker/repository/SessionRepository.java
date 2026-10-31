package rw.auca.niti_tracker.repository;

import java.time.LocalDate;
import rw.auca.niti_tracker.entity.SessionStatus;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import rw.auca.niti_tracker.entity.Session;
import java.util.UUID;

@Repository
public interface SessionRepository extends JpaRepository<Session, UUID> {
    List<Session> findByStatusOrderBySessionDateAsc(SessionStatus status);

    List<Session> findBySessionDateBetweenOrderBySessionDateAsc(LocalDate start, LocalDate end);

    boolean existsByOrganizerIdAndSessionDateAndStatusNot(UUID organizerId, LocalDate sessionDate, SessionStatus status);

    @Query("SELECT s.status, COUNT(s) FROM Session s GROUP BY s.status")
    List<Object[]> countSessionsByStatus();

    @Modifying
    @Query("UPDATE Session s SET s.status = rw.auca.niti_tracker.entity.SessionStatus.CALLED_OFF WHERE s.organizer.id = :organizerId AND s.sessionDate = :date AND s.status != rw.auca.niti_tracker.entity.SessionStatus.CLOSED")
    int cancelSessionsOnDate(@Param("organizerId") UUID organizerId, @Param("date") LocalDate date);

    long countBySessionDate(LocalDate sessionDate);

    long countByStatus(SessionStatus status);
}
