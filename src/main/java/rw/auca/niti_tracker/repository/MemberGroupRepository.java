package rw.auca.niti_tracker.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import rw.auca.niti_tracker.entity.MemberGroup;
import java.util.List;
import java.util.UUID;

@Repository
public interface MemberGroupRepository extends JpaRepository<MemberGroup, UUID> {
    List<MemberGroup> findByOrganizationNameIgnoreCaseOrderByGroupNameAsc(String organizationName);

    @Query("SELECT DISTINCT s.memberGroup FROM Session s WHERE s.organizer.id = :organizerId")
    List<MemberGroup> findMemberGroupsByOrganizerId(@Param("organizerId") UUID organizerId);
}
