package rw.auca.niti_tracker.entity;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.UUID;

@Entity
@Table(name = "session")
public class Session {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    private LocalDate sessionDate;

    @Enumerated(EnumType.STRING)
    private SessionStatus status;

    private String topic;

    private String startTime;

    @ManyToOne
    @JoinColumn(name = "member_group_id")
    private MemberGroup memberGroup;

    @ManyToOne
    @JoinColumn(name = "organizer_id")
    private Organizer organizer;

    public Session() {
    }

    public Session(LocalDate sessionDate, SessionStatus status, String topic, String startTime, MemberGroup memberGroup, Organizer organizer) {
        this.sessionDate = sessionDate;
        this.status = status;
        this.topic = topic;
        this.startTime = startTime;
        this.memberGroup = memberGroup;
        this.organizer = organizer;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public LocalDate getSessionDate() {
        return sessionDate;
    }

    public void setSessionDate(LocalDate sessionDate) {
        this.sessionDate = sessionDate;
    }

    public SessionStatus getStatus() {
        return status;
    }

    public void setStatus(SessionStatus status) {
        this.status = status;
    }

    public String getTopic() {
        return topic;
    }

    public void setTopic(String topic) {
        this.topic = topic;
    }

    public String getStartTime() {
        return startTime;
    }

    public void setStartTime(String startTime) {
        this.startTime = startTime;
    }

    public MemberGroup getMemberGroup() {
        return memberGroup;
    }

    public void setMemberGroup(MemberGroup memberGroup) {
        this.memberGroup = memberGroup;
    }

    public Organizer getOrganizer() {
        return organizer;
    }

    public void setOrganizer(Organizer organizer) {
        this.organizer = organizer;
    }
}

