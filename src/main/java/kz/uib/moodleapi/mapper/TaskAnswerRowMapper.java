package kz.uib.moodleapi.mapper;

import org.springframework.jdbc.core.RowMapper;

import kz.uib.moodleapi.entity.TaskAnswer;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.OffsetDateTime;

public class TaskAnswerRowMapper implements RowMapper<TaskAnswer> {
    @Override
    public TaskAnswer mapRow(ResultSet rs, int rowNum) throws SQLException {
        TaskAnswer taskAnswer = new TaskAnswer();
        taskAnswer.setId(rs.getLong("id"));
        taskAnswer.setTaskId(rs.getLong("task_id"));
        taskAnswer.setType(rs.getString("type"));
        taskAnswer.setTitle(rs.getString("title"));
        taskAnswer.setDescription(rs.getString("description"));
        taskAnswer.setFile(rs.getBytes("file"));
        taskAnswer.setStartedTime(rs.getObject("started_time", OffsetDateTime.class));
        taskAnswer.setExpiredTime(rs.getObject("expired_time", OffsetDateTime.class));
        taskAnswer.setCreatedTime(rs.getObject("created_time", OffsetDateTime.class));
        taskAnswer.setUpdatedTime(rs.getObject("updated_time", OffsetDateTime.class));
        return taskAnswer;
    }
}
