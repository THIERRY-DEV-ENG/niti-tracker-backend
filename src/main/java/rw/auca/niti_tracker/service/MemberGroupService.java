package rw.auca.niti_tracker.service;

import org.springframework.stereotype.Service;
import rw.auca.niti_tracker.entity.MemberGroup;
import rw.auca.niti_tracker.repository.MemberGroupRepository;
import rw.auca.niti_tracker.repository.OrganizerRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class MemberGroupService {

    private final MemberGroupRepository memberGroupRepository;
    private final OrganizerRepository organizerRepository;

    public MemberGroupService(MemberGroupRepository memberGroupRepository, OrganizerRepository organizerRepository) {
        this.memberGroupRepository = memberGroupRepository;
        this.organizerRepository = organizerRepository;
    }

    public String saveMemberGroup(MemberGroup memberGroup) {
        memberGroupRepository.save(memberGroup);
        return "Member group saved successfully";
    }

    public List<MemberGroup> getAllMemberGroups() {
        return memberGroupRepository.findAll();
    }

    public Optional<MemberGroup> getMemberGroupById(UUID id) {
        return memberGroupRepository.findById(id);
    }

    public String updateMemberGroup(UUID id, MemberGroup updatedGroup) {
        Optional<MemberGroup> existingOpt = memberGroupRepository.findById(id);
        if (existingOpt.isEmpty()) {
            return "The member group with that id does not exist";
        }

        MemberGroup existing = existingOpt.get();
        existing.setGroupName(updatedGroup.getGroupName());
        existing.setOrganizationName(updatedGroup.getOrganizationName());
        existing.setGroupCode(updatedGroup.getGroupCode());
        existing.setContactEmail(updatedGroup.getContactEmail());
        memberGroupRepository.save(existing);

        return "Member group updated successfully";
    }

    public String deleteMemberGroup(UUID id) {
        Optional<MemberGroup> existingOpt = memberGroupRepository.findById(id);
        if (existingOpt.isEmpty()) {
            return "The member group with that id does not exist";
        }

        memberGroupRepository.delete(existingOpt.get());
        return "Member group deleted successfully";
    }

    public List<MemberGroup> getMemberGroupsByOrganizationName(String organizationName) {
        return memberGroupRepository.findByOrganizationNameIgnoreCaseOrderByGroupNameAsc(organizationName);
    }

    public Optional<List<MemberGroup>> getMemberGroupsByOrganizer(UUID organizerId) {
        if (!organizerRepository.existsById(organizerId)) {
            return Optional.empty();
        }
        return Optional.of(memberGroupRepository.findMemberGroupsByOrganizerId(organizerId));
    }
}
