package kz.uib.moodleapi.mapper;

import org.springframework.jdbc.core.RowMapper;

import kz.uib.moodleapi.entity.User;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.OffsetDateTime;

public class UserRowMapper implements RowMapper<User> {
    @Override
    public User mapRow(ResultSet rs, int rowNum) throws SQLException {
        User user = new User();
        user.setId(rs.getLong("id"));
        user.setFio(rs.getString("fio"));
        user.setDateOfBirth(rs.getString("date_of_birth")); // Changed to getString
        user.setAddress(rs.getString("address"));
        user.setBankCardNumber(rs.getString("bank_card_number"));
        user.setBarCode(rs.getString("bar_code"));
        user.setPassword(rs.getString("password"));
        user.setPhoneNumber(rs.getString("phone_number"));
        user.setEmail(rs.getString("email"));
        user.setIin(rs.getString("iin"));
        user.setIsMale(rs.getBoolean("is_male"));
        user.setIsResident(rs.getBoolean("is_resident"));
        user.setCreatedTime(rs.getObject("created_time", OffsetDateTime.class));
        user.setUpdatedTime(rs.getObject("updated_time", OffsetDateTime.class));
        return user;
    }
}
