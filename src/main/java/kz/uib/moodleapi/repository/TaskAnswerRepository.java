package kz.uib.moodleapi.repository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import kz.uib.moodleapi.entity.TaskAnswer;
import kz.uib.moodleapi.mapper.TaskAnswerRowMapper;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public class TaskAnswerRepository {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    public List<TaskAnswer> findAll() {
        return jdbcTemplate.query("SELECT * FROM task_answer", new TaskAnswerRowMapper());
    }

    public Optional<TaskAnswer> findById(Long id) {
        return jdbcTemplate.query("SELECT * FROM task_answer WHERE id = ?", new TaskAnswerRowMapper(), id)
                .stream().findFirst();
    }

    public int save(TaskAnswer taskAnswer) {
        if (taskAnswer.getId() == null) {
            // Insert new taskAnswer
            String sql = "INSERT INTO task_answer (id, task_id, type, title, description, file, started_time, expired_time, created_time, updated_time) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
            Long newId = jdbcTemplate.queryForObject("SELECT COALESCE(MAX(id), 0) + 1 FROM task_answer", Long.class);
            taskAnswer.setId(newId);
            taskAnswer.setCreatedTime(OffsetDateTime.now());
            taskAnswer.setUpdatedTime(OffsetDateTime.now());
            return jdbcTemplate.update(sql, taskAnswer.getId(), taskAnswer.getTaskId(), taskAnswer.getType(), taskAnswer.getTitle(), taskAnswer.getDescription(), taskAnswer.getFile(), taskAnswer.getStartedTime(), taskAnswer.getExpiredTime(), taskAnswer.getCreatedTime(), taskAnswer.getUpdatedTime());
        } else {
            // Update existing taskAnswer
            String sql = "UPDATE task_answer SET task_id = ?, type = ?, title = ?, description = ?, file = ?, started_time = ?, expired_time = ?, updated_time = ? WHERE id = ?";
            taskAnswer.setUpdatedTime(OffsetDateTime.now());
            return jdbcTemplate.update(sql, taskAnswer.getTaskId(), taskAnswer.getType(), taskAnswer.getTitle(), taskAnswer.getDescription(), taskAnswer.getFile(), taskAnswer.getStartedTime(), taskAnswer.getExpiredTime(), taskAnswer.getUpdatedTime(), taskAnswer.getId());
        }
    }

    public int deleteById(Long id) {
        return jdbcTemplate.update("DELETE FROM task_answer WHERE id = ?", id);
    }
}
