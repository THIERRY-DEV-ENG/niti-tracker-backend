package rw.auca.niti_tracker.entity;

import jakarta.persistence.*;
import java.util.UUID;

@Entity
@Table(name = "member_group")
public class MemberGroup {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    private String groupName;

    private String organizationName;

    @Column(nullable = false, unique = true)
    private String groupCode;

    private String contactEmail;

    public MemberGroup() {
    }

    public MemberGroup(String groupName, String organizationName, String groupCode, String contactEmail) {
        this.groupName = groupName;
        this.organizationName = organizationName;
        this.groupCode = groupCode;
        this.contactEmail = contactEmail;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getGroupName() {
        return groupName;
    }

    public void setGroupName(String groupName) {
        this.groupName = groupName;
    }

    public String getOrganizationName() {
        return organizationName;
    }

    public void setOrganizationName(String organizationName) {
        this.organizationName = organizationName;
    }

    public String getGroupCode() {
        return groupCode;
    }

    public void setGroupCode(String groupCode) {
        this.groupCode = groupCode;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public void setContactEmail(String contactEmail) {
        this.contactEmail = contactEmail;
    }
}
