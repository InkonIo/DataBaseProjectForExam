package kz.uib.moodleapi.repository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import kz.uib.moodleapi.entity.Task;
import kz.uib.moodleapi.mapper.TaskRowMapper;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public class TaskRepository {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    public List<Task> findAll() {
        return jdbcTemplate.query("SELECT * FROM task", new TaskRowMapper());
    }

    public Optional<Task> findById(Long id) {
        return jdbcTemplate.query("SELECT * FROM task WHERE id = ?", new TaskRowMapper(), id)
                .stream().findFirst();
    }

    public int save(Task task) {
        if (task.getId() == null) {
            // Insert new task
            String sql = "INSERT INTO task (id, course_id, type, title, description, file, started_time, expired_time, created_time, updated_time) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
            Long newId = jdbcTemplate.queryForObject("SELECT COALESCE(MAX(id), 0) + 1 FROM task", Long.class);
            task.setId(newId);
            task.setCreatedTime(OffsetDateTime.now());
            task.setUpdatedTime(OffsetDateTime.now());
            return jdbcTemplate.update(sql, task.getId(), task.getCourseId(), task.getType(), task.getTitle(), task.getDescription(), task.getFile(), task.getStartedTime(), task.getExpiredTime(), task.getCreatedTime(), task.getUpdatedTime());
        } else {
            // Update existing task
            String sql = "UPDATE task SET course_id = ?, type = ?, title = ?, description = ?, file = ?, started_time = ?, expired_time = ?, updated_time = ? WHERE id = ?";
            task.setUpdatedTime(OffsetDateTime.now());
            return jdbcTemplate.update(sql, task.getCourseId(), task.getType(), task.getTitle(), task.getDescription(), task.getFile(), task.getStartedTime(), task.getExpiredTime(), task.getUpdatedTime(), task.getId());
        }
    }

    public int deleteById(Long id) {
        return jdbcTemplate.update("DELETE FROM task WHERE id = ?", id);
    }
}
