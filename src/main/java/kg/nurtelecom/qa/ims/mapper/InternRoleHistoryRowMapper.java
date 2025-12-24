package kg.nurtelecom.qa.ims.mapper;

import kg.nurtelecom.qa.ims.model.InternRoleHistory;
import org.springframework.jdbc.core.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.UUID;

public class InternRoleHistoryRowMapper implements RowMapper<InternRoleHistory> {
    @Override
    public InternRoleHistory mapRow(ResultSet resultSet, int rowNum) throws SQLException {
        InternRoleHistory internRoleHistory = new InternRoleHistory();

        internRoleHistory.setId(resultSet.getObject("id", UUID.class));
        internRoleHistory.setDeleted(resultSet.getBoolean("is_deleted"));

        Timestamp startTime = resultSet.getTimestamp("start_time");
        if (startTime != null) {
            internRoleHistory.setStartTime(startTime.toLocalDateTime());
        }

        Timestamp endTime = resultSet.getTimestamp("end_time");
        if (endTime != null) {
            internRoleHistory.setEndTime(endTime.toLocalDateTime());
        }

        internRoleHistory.setCreatedAt(resultSet.getTimestamp("created_at").toLocalDateTime());
        internRoleHistory.setUpdatedAt(resultSet.getTimestamp("updated_at").toLocalDateTime());

        if (resultSet.getObject("intern_id") != null) {
            internRoleHistory.setInternId(resultSet.getObject("intern_id", UUID.class));
        }
        if (resultSet.getObject("intern_role_id") != null) {
            internRoleHistory.setInternRoleId(resultSet.getObject("intern_role_id", UUID.class));
        }
        return internRoleHistory;
    }
}
