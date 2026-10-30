package rw.auca.niti_tracker.entity;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.UUID;

@Entity
@Table(name = "attendance_entry")
public class AttendanceEntry {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    private String memberName;

    private String remark;

    private int minutesPresent;

    private LocalDate recordedDate;

    @ManyToOne
    @JoinColumn(name = "session_id")
    private Session session;

    public AttendanceEntry() {
    }

    public AttendanceEntry(String memberName, String remark, int minutesPresent, LocalDate recordedDate, Session session) {
        this.memberName = memberName;
        this.remark = remark;
        this.minutesPresent = minutesPresent;
        this.recordedDate = recordedDate;
        this.session = session;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getMemberName() {
        return memberName;
    }

    public void setMemberName(String memberName) {
        this.memberName = memberName;
    }

    public String getRemark() {
        return remark;
    }

    public void setRemark(String remark) {
        this.remark = remark;
    }

    public int getMinutesPresent() {
        return minutesPresent;
    }

    public void setMinutesPresent(int minutesPresent) {
        this.minutesPresent = minutesPresent;
    }

    public LocalDate getRecordedDate() {
        return recordedDate;
    }

    public void setRecordedDate(LocalDate recordedDate) {
        this.recordedDate = recordedDate;
    }

    public Session getSession() {
        return session;
    }

    public void setSession(Session session) {
        this.session = session;
    }
}

