package rw.auca.niti_tracker.service;

import org.springframework.stereotype.Service;
import rw.auca.niti_tracker.entity.Organizer;
import rw.auca.niti_tracker.repository.OrganizerRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class OrganizerService {

    private final OrganizerRepository organizerRepository;

    public OrganizerService(OrganizerRepository organizerRepository) {
        this.organizerRepository = organizerRepository;
    }

    public String saveOrganizer(Organizer organizer) {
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
        existing.setVenue(updatedOrganizer.getVenue());
        existing.setCourses(updatedOrganizer.getCourses());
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
}
