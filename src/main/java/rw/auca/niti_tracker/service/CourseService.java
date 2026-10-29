package rw.auca.niti_tracker.service;

import org.springframework.stereotype.Service;
import rw.auca.niti_tracker.entity.Course;
import rw.auca.niti_tracker.repository.CourseRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class CourseService {

    private final CourseRepository courseRepository;

    public CourseService(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    public String saveCourse(Course course) {
        courseRepository.save(course);
        return "Course saved successfully";
    }

    public List<Course> getAllCourses() {
        return courseRepository.findAll();
    }

    public Optional<Course> getCourseById(UUID id) {
        return courseRepository.findById(id);
    }

    public String updateCourse(UUID id, Course updatedCourse) {
        Optional<Course> existingCourseOpt = courseRepository.findById(id);
        if (existingCourseOpt.isEmpty()) {
            return "The course with that id does not exist";
        }

        Course existingCourse = existingCourseOpt.get();
        existingCourse.setName(updatedCourse.getName());
        courseRepository.save(existingCourse);

        return "Course updated successfully";
    }

    public String deleteCourse(UUID id) {
        Optional<Course> existingCourseOpt = courseRepository.findById(id);
        if (existingCourseOpt.isEmpty()) {
            return "The course with that id does not exist";
        }

        courseRepository.delete(existingCourseOpt.get());
        return "Course deleted successfully";
    }

    public List<Course> getUnusedCourses() {
        return courseRepository.findUnusedCourses();
    }
}
