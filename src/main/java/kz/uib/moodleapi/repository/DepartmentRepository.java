package kz.uib.moodleapi.repository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import kz.uib.moodleapi.entity.Department;
import kz.uib.moodleapi.mapper.DepartmentRowMapper;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public class DepartmentRepository {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    public List<Department> findAll() {
        return jdbcTemplate.query("SELECT * FROM departments", new DepartmentRowMapper());
    }

    public Optional<Department> findById(Long id) {
        return jdbcTemplate.query("SELECT * FROM departments WHERE id = ?", new DepartmentRowMapper(), id)
                .stream().findFirst();
    }

    public int save(Department department) {
        if (department.getId() == null) {
            // Insert new department
            String sql = "INSERT INTO departments (id, code, name, created_time, updated_time) VALUES (?, ?, ?, ?, ?)";
            Long newId = jdbcTemplate.queryForObject("SELECT COALESCE(MAX(id), 0) + 1 FROM departments", Long.class);
            department.setId(newId);
            department.setCreatedTime(OffsetDateTime.now());
            department.setUpdatedTime(OffsetDateTime.now());
            return jdbcTemplate.update(sql, department.getId(), department.getCode(), department.getName(), department.getCreatedTime(), department.getUpdatedTime());
        } else {
            // Update existing department
            String sql = "UPDATE departments SET code = ?, name = ?, updated_time = ? WHERE id = ?";
            department.setUpdatedTime(OffsetDateTime.now());
            return jdbcTemplate.update(sql, department.getCode(), department.getName(), department.getUpdatedTime(), department.getId());
        }
    }

    public int deleteById(Long id) {
        return jdbcTemplate.update("DELETE FROM departments WHERE id = ?", id);
    }
}
