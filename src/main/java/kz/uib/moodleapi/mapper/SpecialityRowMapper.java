package kz.uib.moodleapi.mapper;

import org.springframework.jdbc.core.RowMapper;

import kz.uib.moodleapi.entity.Speciality;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.OffsetDateTime;

public class SpecialityRowMapper implements RowMapper<Speciality> {
    @Override
    public Speciality mapRow(ResultSet rs, int rowNum) throws SQLException {
        Speciality speciality = new Speciality();
        speciality.setId(rs.getLong("id"));
        speciality.setCode(rs.getString("code"));
        speciality.setName(rs.getString("name"));
        speciality.setDepartmentId(rs.getLong("department_id"));
        speciality.setCreatedTime(rs.getObject("created_time", OffsetDateTime.class));
        speciality.setUpdatedTime(rs.getObject("updated_time", OffsetDateTime.class));
        return speciality;
    }
}
