package kz.uib.moodleapi.mapper;

import org.springframework.jdbc.core.RowMapper;

import kz.uib.moodleapi.entity.Student;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.OffsetDateTime;

public class StudentRowMapper implements RowMapper<Student> {
    @Override
    public Student mapRow(ResultSet rs, int rowNum) throws SQLException {
        Student student = new Student();
        student.setId(rs.getLong("id"));
        student.setUserId(rs.getLong("user_id"));
        student.setGroupId(rs.getLong("group_id"));
        student.setHasGrant(rs.getBoolean("has_grant"));
        student.setEducationStartedTime(rs.getObject("education_started_time", OffsetDateTime.class));
        return student;
    }
}
