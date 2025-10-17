package kz.uib.moodleapi.mapper;

import org.springframework.jdbc.core.RowMapper;

import kz.uib.moodleapi.entity.Group;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.OffsetDateTime;

public class GroupRowMapper implements RowMapper<Group> {
    @Override
    public Group mapRow(ResultSet rs, int rowNum) throws SQLException {
        Group group = new Group();
        group.setId(rs.getLong("id"));
        group.setSpecialityId(rs.getLong("speciality_id"));
        group.setLang(rs.getString("lang"));
        group.setStartedTime(rs.getObject("started_time", OffsetDateTime.class));
        group.setFinishedTime(rs.getObject("finished_time", OffsetDateTime.class));
        group.setCreatedTime(rs.getObject("created_time", OffsetDateTime.class));
        group.setUpdatedTime(rs.getObject("updated_time", OffsetDateTime.class));
        return group;
    }
}
