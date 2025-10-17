package kz.uib.moodleapi.mapper;

import org.springframework.jdbc.core.RowMapper;

import kz.uib.moodleapi.entity.Course;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.OffsetDateTime;

public class CourseRowMapper implements RowMapper<Course> {
    @Override
    public Course mapRow(ResultSet rs, int rowNum) throws SQLException {
        Course course = new Course();
        course.setId(rs.getLong("id"));
        course.setGroupId(rs.getLong("group_id"));
        course.setStartedTime(rs.getObject("started_time", OffsetDateTime.class));
        course.setFinishedTime(rs.getObject("finished_time", OffsetDateTime.class));
        course.setCreatedTime(rs.getObject("created_time", OffsetDateTime.class));
        course.setUpdatedTime(rs.getObject("updated_time", OffsetDateTime.class));
        return course;
    }
}
