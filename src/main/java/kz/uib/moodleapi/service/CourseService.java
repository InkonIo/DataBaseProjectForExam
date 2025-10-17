package kz.uib.moodleapi.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import kz.uib.moodleapi.entity.Course;
import kz.uib.moodleapi.entity.Task;
import kz.uib.moodleapi.repository.CourseRepository;

import java.util.List;
import java.util.Optional;

@Service
public class CourseService {

    @Autowired
    private CourseRepository courseRepository;

    public List<Course> getAllCourses() {
        return courseRepository.findAll();
    }

    public Optional<Course> getCourseById(Long id) {
        return courseRepository.findById(id);
    }

    public int addCourse(Course course) {
        return courseRepository.save(course);
    }

    public int updateCourse(Course course) {
        return courseRepository.save(course);
    }

    public int deleteCourse(Long id) {
        return courseRepository.deleteById(id);
    }

    public List<Task> getTasksByCourseId(Long courseId) {
        return courseRepository.findTasksByCourseId(courseId);
    }
}
