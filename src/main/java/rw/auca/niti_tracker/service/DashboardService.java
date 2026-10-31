package rw.auca.niti_tracker.service;

import org.springframework.stereotype.Service;
import rw.auca.niti_tracker.entity.SessionStatus;
import rw.auca.niti_tracker.repository.*;

import java.time.LocalDate;
import java.util.LinkedHashMap;
import java.util.Map;

@Service
public class DashboardService {

    private final MemberGroupRepository memberGroupRepository;
    private final OrganizerRepository organizerRepository;
    private final VenueRepository venueRepository;
    private final SessionRepository sessionRepository;
    private final AttendanceEntryRepository attendanceEntryRepository;

    public DashboardService(MemberGroupRepository memberGroupRepository,
                            OrganizerRepository organizerRepository,
                            VenueRepository venueRepository,
                            SessionRepository sessionRepository,
                            AttendanceEntryRepository attendanceEntryRepository) {
        this.memberGroupRepository = memberGroupRepository;
        this.organizerRepository = organizerRepository;
        this.venueRepository = venueRepository;
        this.sessionRepository = sessionRepository;
        this.attendanceEntryRepository = attendanceEntryRepository;
    }

    public Map<String, Long> getDashboardSummary() {
        Map<String, Long> summary = new LinkedHashMap<>();

        summary.put("memberGroups", memberGroupRepository.count());
        summary.put("organizers", organizerRepository.count());
        summary.put("freeVenues", (long) venueRepository.findFreeVenues().size());
        summary.put("sessionsToday", sessionRepository.countBySessionDate(LocalDate.now()));
        summary.put("planned", sessionRepository.countByStatus(SessionStatus.PLANNED));
        summary.put("attendanceEntries", attendanceEntryRepository.count());

        return summary;
    }
}

