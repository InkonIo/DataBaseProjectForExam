package kz.uib.moodleapi.repository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import kz.uib.moodleapi.entity.Course;
import kz.uib.moodleapi.entity.Task;
import kz.uib.moodleapi.mapper.CourseRowMapper;
import kz.uib.moodleapi.mapper.TaskRowMapper;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public class CourseRepository {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    public List<Course> findAll() {
        return jdbcTemplate.query("SELECT * FROM courses", new CourseRowMapper());
    }

    public Optional<Course> findById(Long id) {
        return jdbcTemplate.query("SELECT * FROM courses WHERE id = ?", new CourseRowMapper(), id)
                .stream().findFirst();
    }

    public int save(Course course) {
        if (course.getId() == null) {
            // Insert new course
            String sql = "INSERT INTO courses (id, group_id, started_time, finished_time, created_time, updated_time) VALUES (?, ?, ?, ?, ?, ?)";
            Long newId = jdbcTemplate.queryForObject("SELECT COALESCE(MAX(id), 0) + 1 FROM courses", Long.class);
            course.setId(newId);
            course.setCreatedTime(OffsetDateTime.now());
            course.setUpdatedTime(OffsetDateTime.now());
            return jdbcTemplate.update(sql, course.getId(), course.getGroupId(), course.getStartedTime(), course.getFinishedTime(), course.getCreatedTime(), course.getUpdatedTime());
        } else {
            // Update existing course
            String sql = "UPDATE courses SET group_id = ?, started_time = ?, finished_time = ?, updated_time = ? WHERE id = ?";
            course.setUpdatedTime(OffsetDateTime.now());
            return jdbcTemplate.update(sql, course.getGroupId(), course.getStartedTime(), course.getFinishedTime(), course.getUpdatedTime(), course.getId());
        }
    }

    public int deleteById(Long id) {
        return jdbcTemplate.update("DELETE FROM courses WHERE id = ?", id);
    }

    public List<Task> findTasksByCourseId(Long courseId) {
        String sql = "SELECT t.* FROM task t JOIN courses c ON t.course_id = c.id WHERE c.id = ?";
        return jdbcTemplate.query(sql, new TaskRowMapper(), courseId);
    }
}
