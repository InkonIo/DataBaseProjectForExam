package kz.uib.moodleapi.repository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import kz.uib.moodleapi.entity.User;
import kz.uib.moodleapi.mapper.UserRowMapper;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public class UserRepository {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    public List<User> findAll() {
        return jdbcTemplate.query("SELECT * FROM users", new UserRowMapper());
    }

    public Optional<User> findById(Long id) {
        return jdbcTemplate.query("SELECT * FROM users WHERE id = ?", new UserRowMapper(), id)
                .stream().findFirst();
    }

    public int save(User user) {
        if (user.getId() == null) {
            // Insert new user
            String sql = "INSERT INTO users (id, fio, date_of_birth, address, bank_card_number, bar_code, password, phone_number, email, iin, is_male, is_resident, created_time, updated_time) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
            Long newId = jdbcTemplate.queryForObject("SELECT COALESCE(MAX(id), 0) + 1 FROM users", Long.class);
            user.setId(newId);
            user.setCreatedTime(OffsetDateTime.now());
            user.setUpdatedTime(OffsetDateTime.now());
            return jdbcTemplate.update(sql, user.getId(), user.getFio(), user.getDateOfBirth(), user.getAddress(), user.getBankCardNumber(), user.getBarCode(), user.getPassword(), user.getPhoneNumber(), user.getEmail(), user.getIin(), user.getIsMale(), user.getIsResident(), user.getCreatedTime(), user.getUpdatedTime());
        } else {
            // Update existing user
            String sql = "UPDATE users SET fio = ?, date_of_birth = ?, address = ?, bank_card_number = ?, bar_code = ?, password = ?, phone_number = ?, email = ?, iin = ?, is_male = ?, is_resident = ?, updated_time = ? WHERE id = ?";
            user.setUpdatedTime(OffsetDateTime.now());
            return jdbcTemplate.update(sql, user.getFio(), user.getDateOfBirth(), user.getAddress(), user.getBankCardNumber(), user.getBarCode(), user.getPassword(), user.getPhoneNumber(), user.getEmail(), user.getIin(), user.getIsMale(), user.getIsResident(), user.getUpdatedTime(), user.getId());
        }
    }

    public int deleteById(Long id) {
        return jdbcTemplate.update("DELETE FROM users WHERE id = ?", id);
    }
}
