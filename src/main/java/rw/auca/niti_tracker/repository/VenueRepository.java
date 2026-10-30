package rw.auca.niti_tracker.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.Query;
import rw.auca.niti_tracker.entity.Venue;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface VenueRepository extends JpaRepository<Venue, UUID> {
 @Query("SELECT v FROM Venue v WHERE NOT EXISTS (SELECT o FROM Organizer o WHERE o.venue = v) ORDER BY v.roomNumber ASC")
    List<Venue> findFreeVenues();    

    Optional<Venue> findByRoomNumber(int roomNumber);
}
