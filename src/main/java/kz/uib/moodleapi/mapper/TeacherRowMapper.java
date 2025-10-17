package kz.uib.moodleapi.mapper;

import org.springframework.jdbc.core.RowMapper;

import kz.uib.moodleapi.entity.Teacher;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.OffsetDateTime;

public class TeacherRowMapper implements RowMapper<Teacher> {
    @Override
    public Teacher mapRow(ResultSet rs, int rowNum) throws SQLException {
        Teacher teacher = new Teacher();
        teacher.setId(rs.getLong("id"));
        teacher.setDepartmentId(rs.getLong("department_id"));
        teacher.setUserId(rs.getLong("user_id"));
        teacher.setSalary(rs.getDouble("salary"));
        teacher.setIsFullTime(rs.getBoolean("is_full_time"));
        teacher.setDegree(rs.getString("degree"));
        teacher.setStudyingStartedTime(rs.getObject("studying_started_time", OffsetDateTime.class));
        return teacher;
    }
}
