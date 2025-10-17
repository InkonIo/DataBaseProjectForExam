package kz.uib.moodleapi.repository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import kz.uib.moodleapi.entity.Group;
import kz.uib.moodleapi.entity.Student;
import kz.uib.moodleapi.mapper.GroupRowMapper;
import kz.uib.moodleapi.mapper.StudentRowMapper;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public class GroupRepository {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    public List<Group> findAll() {
        return jdbcTemplate.query("SELECT * FROM groups", new GroupRowMapper());
    }

    public Optional<Group> findById(Long id) {
        return jdbcTemplate.query("SELECT * FROM groups WHERE id = ?", new GroupRowMapper(), id)
                .stream().findFirst();
    }

    public int save(Group group) {
        if (group.getId() == null) {
            // Insert new group
            String sql = "INSERT INTO groups (id, speciality_id, lang, started_time, finished_time, created_time, updated_time) VALUES (?, ?, ?, ?, ?, ?, ?)";
            Long newId = jdbcTemplate.queryForObject("SELECT COALESCE(MAX(id), 0) + 1 FROM groups", Long.class);
            group.setId(newId);
            group.setCreatedTime(OffsetDateTime.now());
            group.setUpdatedTime(OffsetDateTime.now());
            return jdbcTemplate.update(sql, group.getId(), group.getSpecialityId(), group.getLang(), group.getStartedTime(), group.getFinishedTime(), group.getCreatedTime(), group.getUpdatedTime());
        } else {
            // Update existing group
            String sql = "UPDATE groups SET speciality_id = ?, lang = ?, started_time = ?, finished_time = ?, updated_time = ? WHERE id = ?";
            group.setUpdatedTime(OffsetDateTime.now());
            return jdbcTemplate.update(sql, group.getSpecialityId(), group.getLang(), group.getStartedTime(), group.getFinishedTime(), group.getUpdatedTime(), group.getId());
        }
    }

    public int deleteById(Long id) {
        return jdbcTemplate.update("DELETE FROM groups WHERE id = ?", id);
    }

    public List<Student> findStudentsByGroupId(Long groupId) {
        String sql = "SELECT s.* FROM students s JOIN groups g ON s.group_id = g.id WHERE g.id = ?";
        return jdbcTemplate.query(sql, new StudentRowMapper(), groupId);
    }
}
