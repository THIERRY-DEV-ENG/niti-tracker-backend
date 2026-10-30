package rw.auca.niti_tracker.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import rw.auca.niti_tracker.entity.AttendanceEntry;
import rw.auca.niti_tracker.entity.Session;
import java.util.List;
import java.util.UUID;

@Repository
public interface AttendanceEntryRepository extends JpaRepository<AttendanceEntry, UUID> {
    List<AttendanceEntry> findBySessionId(UUID sessionId);

    @Query("SELECT a FROM AttendanceEntry a WHERE a.session.memberGroup.groupCode = :groupCode ORDER BY a.recordedDate DESC")
    List<AttendanceEntry> findByMemberGroupCode(@Param("groupCode") String groupCode);

    boolean existsBySession(Session session);
}
