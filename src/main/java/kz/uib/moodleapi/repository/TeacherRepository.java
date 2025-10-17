package kz.uib.moodleapi.repository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import kz.uib.moodleapi.entity.Teacher;
import kz.uib.moodleapi.mapper.TeacherRowMapper;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public class TeacherRepository {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    public List<Teacher> findAll() {
        return jdbcTemplate.query("SELECT * FROM teachers", new TeacherRowMapper());
    }

    public Optional<Teacher> findById(Long id) {
        return jdbcTemplate.query("SELECT * FROM teachers WHERE id = ?", new TeacherRowMapper(), id)
                .stream().findFirst();
    }

    public int save(Teacher teacher) {
        if (teacher.getId() == null) {
            // Insert new teacher
            String sql = "INSERT INTO teachers (id, department_id, user_id, salary, is_full_time, degree, studying_started_time) VALUES (?, ?, ?, ?, ?, ?, ?)";
            Long newId = jdbcTemplate.queryForObject("SELECT COALESCE(MAX(id), 0) + 1 FROM teachers", Long.class);
            teacher.setId(newId);
            teacher.setStudyingStartedTime(OffsetDateTime.now()); // Assuming studyingStartedTime is set on creation
            return jdbcTemplate.update(sql, teacher.getId(), teacher.getDepartmentId(), teacher.getUserId(), teacher.getSalary(), teacher.getIsFullTime(), teacher.getDegree(), teacher.getStudyingStartedTime());
        } else {
            // Update existing teacher
            String sql = "UPDATE teachers SET department_id = ?, user_id = ?, salary = ?, is_full_time = ?, degree = ?, studying_started_time = ? WHERE id = ?";
            return jdbcTemplate.update(sql, teacher.getDepartmentId(), teacher.getUserId(), teacher.getSalary(), teacher.getIsFullTime(), teacher.getDegree(), teacher.getStudyingStartedTime(), teacher.getId());
        }
    }

    public int deleteById(Long id) {
        return jdbcTemplate.update("DELETE FROM teachers WHERE id = ?", id);
    }

    public List<Teacher> findTeachersByDepartmentId(Long departmentId) {
        String sql = "SELECT t.* FROM teachers t JOIN departments d ON t.department_id = d.id WHERE d.id = ?";
        return jdbcTemplate.query(sql, new TeacherRowMapper(), departmentId);
    }
}
