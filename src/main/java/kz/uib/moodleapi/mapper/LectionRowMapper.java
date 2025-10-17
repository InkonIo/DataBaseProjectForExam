package kz.uib.moodleapi.mapper;

import org.springframework.jdbc.core.RowMapper;

import kz.uib.moodleapi.entity.Lection;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.OffsetDateTime;

public class LectionRowMapper implements RowMapper<Lection> {
    @Override
    public Lection mapRow(ResultSet rs, int rowNum) throws SQLException {
        Lection lection = new Lection();
        lection.setId(rs.getLong("id"));
        lection.setTitle(rs.getString("title"));
        lection.setDescription(rs.getString("description"));
        lection.setFile(rs.getBytes("file"));
        lection.setCreatedTime(rs.getObject("created_time", OffsetDateTime.class));
        lection.setUpdatedTime(rs.getObject("updated_time", OffsetDateTime.class));
        return lection;
    }
}
