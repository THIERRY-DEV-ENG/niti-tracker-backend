package rw.auca.niti_tracker.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import rw.auca.niti_tracker.entity.MemberGroup;
import java.util.List;
import java.util.UUID;

@Repository
public interface MemberGroupRepository extends JpaRepository<MemberGroup, UUID> {
    List<MemberGroup> findByOrganizationNameIgnoreCaseOrderByGroupNameAsc(String organizationName);
}
