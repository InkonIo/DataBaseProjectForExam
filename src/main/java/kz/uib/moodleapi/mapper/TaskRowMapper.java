package kz.uib.moodleapi.mapper;

import org.springframework.jdbc.core.RowMapper;

import kz.uib.moodleapi.entity.Task;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.OffsetDateTime;

public class TaskRowMapper implements RowMapper<Task> {
    @Override
    public Task mapRow(ResultSet rs, int rowNum) throws SQLException {
        Task task = new Task();
        task.setId(rs.getLong("id"));
        task.setCourseId(rs.getLong("course_id"));
        task.setType(rs.getString("type"));
        task.setTitle(rs.getString("title"));
        task.setDescription(rs.getString("description"));
        task.setFile(rs.getBytes("file"));
        task.setStartedTime(rs.getObject("started_time", OffsetDateTime.class));
        task.setExpiredTime(rs.getObject("expired_time", OffsetDateTime.class));
        task.setCreatedTime(rs.getObject("created_time", OffsetDateTime.class));
        task.setUpdatedTime(rs.getObject("updated_time", OffsetDateTime.class));
        return task;
    }
}
