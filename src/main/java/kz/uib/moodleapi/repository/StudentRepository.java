package kz.uib.moodleapi.repository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import kz.uib.moodleapi.entity.Student;
import kz.uib.moodleapi.mapper.StudentRowMapper;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public class StudentRepository {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    public List<Student> findAll() {
        return jdbcTemplate.query("SELECT * FROM students", new StudentRowMapper());
    }

    public Optional<Student> findById(Long id) {
        return jdbcTemplate.query("SELECT * FROM students WHERE id = ?", new StudentRowMapper(), id)
                .stream().findFirst();
    }

    public int save(Student student) {
        if (student.getId() == null) {
            // Insert new student
            String sql = "INSERT INTO students (id, user_id, group_id, has_grant, education_started_time) VALUES (?, ?, ?, ?, ?)";
            Long newId = jdbcTemplate.queryForObject("SELECT COALESCE(MAX(id), 0) + 1 FROM students", Long.class);
            student.setId(newId);
            student.setEducationStartedTime(OffsetDateTime.now());
            return jdbcTemplate.update(sql, student.getId(), student.getUserId(), student.getGroupId(), student.isHasGrant(), student.getEducationStartedTime());
        } else {
            // Update existing student
            String sql = "UPDATE students SET user_id = ?, group_id = ?, has_grant = ?, education_started_time = ? WHERE id = ?";
            return jdbcTemplate.update(sql, student.getUserId(), student.getGroupId(), student.isHasGrant(), student.getEducationStartedTime(), student.getId());
        }
    }

    public int deleteById(Long id) {
        return jdbcTemplate.update("DELETE FROM students WHERE id = ?", id);
    }
}
