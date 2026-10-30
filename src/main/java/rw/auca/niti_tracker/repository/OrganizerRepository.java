package rw.auca.niti_tracker.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import rw.auca.niti_tracker.entity.Organizer;
import rw.auca.niti_tracker.entity.Venue;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.UUID;
import java.util.List;

@Repository
public interface OrganizerRepository extends JpaRepository<Organizer, UUID> {
@Query("SELECT o FROM Organizer o JOIN o.courses c WHERE LOWER(c.name) LIKE LOWER(CONCAT('%', :name, '%'))")
List<Organizer> findByCourseName(@Param("name") String name);

boolean existsByVenue(Venue venue);
}
