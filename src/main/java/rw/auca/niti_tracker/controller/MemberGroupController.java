package rw.auca.niti_tracker.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import rw.auca.niti_tracker.entity.MemberGroup;
import rw.auca.niti_tracker.service.MemberGroupService;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/api/member-groups")
public class MemberGroupController {

    private final MemberGroupService memberGroupService;

    public MemberGroupController(MemberGroupService memberGroupService) {
        this.memberGroupService = memberGroupService;
    }

    @PostMapping("/save")
    public ResponseEntity<String> saveMemberGroup(@RequestBody MemberGroup memberGroup) {
        String message = memberGroupService.saveMemberGroup(memberGroup);
        return new ResponseEntity<>(message, HttpStatus.CREATED);
    }

    @GetMapping("/all")
    public ResponseEntity<List<MemberGroup>> getAllMemberGroups() {
        return ResponseEntity.ok(memberGroupService.getAllMemberGroups());
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getMemberGroupById(@PathVariable UUID id) {
        Optional<MemberGroup> group = memberGroupService.getMemberGroupById(id);
        if (group.isPresent()) {
            return ResponseEntity.ok(group.get());
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("The member group with that id does not exist");
        }
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<String> updateMemberGroup(@PathVariable UUID id, @RequestBody MemberGroup memberGroup) {
        String message = memberGroupService.updateMemberGroup(id, memberGroup);
        if (message.equals("Member group updated successfully")) {
            return ResponseEntity.ok(message);
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(message);
        }
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteMemberGroup(@PathVariable UUID id) {
        String message = memberGroupService.deleteMemberGroup(id);
        if (message.equals("Member group deleted successfully")) {
            return ResponseEntity.ok(message);
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(message);
        }
    }

    @GetMapping("/by-organization-name")
    public ResponseEntity<List<MemberGroup>> getMemberGroupsByOrganizationName(@RequestParam String organizationName) {
        return ResponseEntity.ok(memberGroupService.getMemberGroupsByOrganizationName(organizationName));
    }

    @GetMapping("/of-organizer/{organizerId}")
    public ResponseEntity<?> getMemberGroupsByOrganizer(@PathVariable UUID organizerId) {
        Optional<List<MemberGroup>> groups = memberGroupService.getMemberGroupsByOrganizer(organizerId);
        if (groups.isPresent()) {
            return ResponseEntity.ok(groups.get());
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("The organizer with that id does not exist");
        }
    }
}
