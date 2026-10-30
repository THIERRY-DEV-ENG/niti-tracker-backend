package rw.auca.niti_tracker.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import rw.auca.niti_tracker.entity.AttendanceEntry;
import java.util.List;
import java.util.UUID;

@Repository
public interface AttendanceEntryRepository extends JpaRepository<AttendanceEntry, UUID> {

    List<AttendanceEntry> findBySessionId(UUID sessionId);

}

