package kz.uib.moodleapi.mapper;

import org.springframework.jdbc.core.RowMapper;

import kz.uib.moodleapi.entity.Department;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.OffsetDateTime;

public class DepartmentRowMapper implements RowMapper<Department> {
    @Override
    public Department mapRow(ResultSet rs, int rowNum) throws SQLException {
        Department department = new Department();
        department.setId(rs.getLong("id"));
        department.setCode(rs.getString("code"));
        department.setName(rs.getString("name"));
        department.setCreatedTime(rs.getObject("created_time", OffsetDateTime.class));
        department.setUpdatedTime(rs.getObject("updated_time", OffsetDateTime.class));
        return department;
    }
}
