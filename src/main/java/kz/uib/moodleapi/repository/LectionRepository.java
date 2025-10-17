package kz.uib.moodleapi.repository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import kz.uib.moodleapi.entity.Lection;
import kz.uib.moodleapi.mapper.LectionRowMapper;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public class LectionRepository {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    public List<Lection> findAll() {
        return jdbcTemplate.query("SELECT * FROM lections", new LectionRowMapper());
    }

    public Optional<Lection> findById(Long id) {
        return jdbcTemplate.query("SELECT * FROM lections WHERE id = ?", new LectionRowMapper(), id)
                .stream().findFirst();
    }

    public int save(Lection lection) {
        if (lection.getId() == null) {
            // Insert new lection
            String sql = "INSERT INTO lections (id, title, description, file, created_time, updated_time) VALUES (?, ?, ?, ?, ?, ?)";
            Long newId = jdbcTemplate.queryForObject("SELECT COALESCE(MAX(id), 0) + 1 FROM lections", Long.class);
            lection.setId(newId);
            lection.setCreatedTime(OffsetDateTime.now());
            lection.setUpdatedTime(OffsetDateTime.now());
            return jdbcTemplate.update(sql, lection.getId(), lection.getTitle(), lection.getDescription(), lection.getFile(), lection.getCreatedTime(), lection.getUpdatedTime());
        } else {
            // Update existing lection
            String sql = "UPDATE lections SET title = ?, description = ?, file = ?, updated_time = ? WHERE id = ?";
            lection.setUpdatedTime(OffsetDateTime.now());
            return jdbcTemplate.update(sql, lection.getTitle(), lection.getDescription(), lection.getFile(), lection.getUpdatedTime(), lection.getId());
        }
    }

    public int deleteById(Long id) {
        return jdbcTemplate.update("DELETE FROM lections WHERE id = ?", id);
    }
}
