package rw.auca.niti_tracker.service;

import org.springframework.stereotype.Service;
import rw.auca.niti_tracker.entity.Course;
import rw.auca.niti_tracker.entity.Organizer;
import rw.auca.niti_tracker.entity.Venue;
import rw.auca.niti_tracker.repository.CourseRepository;
import rw.auca.niti_tracker.repository.OrganizerRepository;
import rw.auca.niti_tracker.repository.VenueRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class OrganizerService {

    private final OrganizerRepository organizerRepository;
    private final VenueRepository venueRepository;
    private final CourseRepository courseRepository;

    public OrganizerService(OrganizerRepository organizerRepository,
                            VenueRepository venueRepository,
                            CourseRepository courseRepository) {
        this.organizerRepository = organizerRepository;
        this.venueRepository = venueRepository;
        this.courseRepository = courseRepository;
    }

    public String saveOrganizer(Organizer organizer) {
        if (organizer.getVenue() != null && organizer.getVenue().getId() != null) {
            venueRepository.findById(organizer.getVenue().getId()).ifPresent(organizer::setVenue);
        }
        if (organizer.getCourses() != null && !organizer.getCourses().isEmpty()) {
            List<Course> managedCourses = new ArrayList<>();
            for (Course course : organizer.getCourses()) {
                if (course.getId() != null) {
                    courseRepository.findById(course.getId()).ifPresent(managedCourses::add);
                }
            }
            organizer.setCourses(managedCourses);
        }
        organizerRepository.save(organizer);
        return "Organizer saved successfully";
    }

    public List<Organizer> getAllOrganizers() {
        return organizerRepository.findAll();
    }

    public Optional<Organizer> getOrganizerById(UUID id) {
        return organizerRepository.findById(id);
    }

    public String updateOrganizer(UUID id, Organizer updatedOrganizer) {
        Optional<Organizer> existingOpt = organizerRepository.findById(id);
        if (existingOpt.isEmpty()) {
            return "The organizer with that id does not exist";
        }

        Organizer existing = existingOpt.get();
        existing.setFirstName(updatedOrganizer.getFirstName());
        existing.setLastName(updatedOrganizer.getLastName());
        existing.setEmail(updatedOrganizer.getEmail());

        if (updatedOrganizer.getVenue() != null && updatedOrganizer.getVenue().getId() != null) {
            venueRepository.findById(updatedOrganizer.getVenue().getId()).ifPresent(existing::setVenue);
        } else {
            existing.setVenue(updatedOrganizer.getVenue());
        }

        if (updatedOrganizer.getCourses() != null) {
            List<Course> managedCourses = new ArrayList<>();
            for (Course course : updatedOrganizer.getCourses()) {
                if (course.getId() != null) {
                    courseRepository.findById(course.getId()).ifPresent(managedCourses::add);
                }
            }
            existing.setCourses(managedCourses);
        }

        organizerRepository.save(existing);
        return "Organizer updated successfully";
    }

    public String deleteOrganizer(UUID id) {
        Optional<Organizer> existingOpt = organizerRepository.findById(id);
        if (existingOpt.isEmpty()) {
            return "The organizer with that id does not exist";
        }

        organizerRepository.delete(existingOpt.get());
        return "Organizer deleted successfully";
    }




     public List<Organizer> getOrganizersByCourse(String name) {
        return organizerRepository.findByCourseName(name);
    }

    public String addCourse(UUID organizerId, UUID courseId) {
        Optional<Organizer> orgOpt = organizerRepository.findById(organizerId);
        if (orgOpt.isEmpty()) {
            return "The organizer with that id does not exist";
        }

        Optional<Course> courseOpt = courseRepository.findById(courseId);
        if (courseOpt.isEmpty()) {
            return "That course does not exist";
        }

        Organizer organizer = orgOpt.get();
        Course course = courseOpt.get();

        if (organizer.getCourses() == null) {
            organizer.setCourses(new ArrayList<>());
        }

        for (Course c : organizer.getCourses()) {
            if (c.getId().equals(courseId)) {
                return "The organizer already has that course";
            }
        }

        organizer.getCourses().add(course);
        organizerRepository.save(organizer);
        return "Course added to the organizer";
    }

    public String moveVenue(UUID organizerId, int roomNumber) {
        Optional<Organizer> orgOpt = organizerRepository.findById(organizerId);
        if (orgOpt.isEmpty()) {
            return "The organizer with that id does not exist";
        }

        Optional<Venue> venueOpt = venueRepository.findByRoomNumber(roomNumber);
        if (venueOpt.isEmpty()) {
            return "The venue with that roomNumber does not exist";
        }

        Venue venue = venueOpt.get();
        if (organizerRepository.existsByVenue(venue)) {
            return "That venue is taken by another organizer";
        }

        Organizer organizer = orgOpt.get();
        organizer.setVenue(venue);
        organizerRepository.save(organizer);
        return "Venue changed successfully";
    }
}
