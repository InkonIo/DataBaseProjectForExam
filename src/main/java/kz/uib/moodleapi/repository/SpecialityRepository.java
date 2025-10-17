package kz.uib.moodleapi.repository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import kz.uib.moodleapi.entity.Speciality;
import kz.uib.moodleapi.mapper.SpecialityRowMapper;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public class SpecialityRepository {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    public List<Speciality> findAll() {
        return jdbcTemplate.query("SELECT * FROM specialities", new SpecialityRowMapper());
    }

    public Optional<Speciality> findById(Long id) {
        return jdbcTemplate.query("SELECT * FROM specialities WHERE id = ?", new SpecialityRowMapper(), id)
                .stream().findFirst();
    }

    public int save(Speciality speciality) {
        if (speciality.getId() == null) {
            // Insert new speciality
            String sql = "INSERT INTO specialities (id, code, name, department_id, created_time, updated_time) VALUES (?, ?, ?, ?, ?, ?)";
            Long newId = jdbcTemplate.queryForObject("SELECT COALESCE(MAX(id), 0) + 1 FROM specialities", Long.class);
            speciality.setId(newId);
            speciality.setCreatedTime(OffsetDateTime.now());
            speciality.setUpdatedTime(OffsetDateTime.now());
            return jdbcTemplate.update(sql, speciality.getId(), speciality.getCode(), speciality.getName(), speciality.getDepartmentId(), speciality.getCreatedTime(), speciality.getUpdatedTime());
        } else {
            // Update existing speciality
            String sql = "UPDATE specialities SET code = ?, name = ?, department_id = ?, updated_time = ? WHERE id = ?";
            speciality.setUpdatedTime(OffsetDateTime.now());
            return jdbcTemplate.update(sql, speciality.getCode(), speciality.getName(), speciality.getDepartmentId(), speciality.getUpdatedTime(), speciality.getId());
        }
    }

    public int deleteById(Long id) {
        return jdbcTemplate.update("DELETE FROM specialities WHERE id = ?", id);
    }
}
