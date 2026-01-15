package kg.nurtelecom.qa.ims.mapper;

import kg.nurtelecom.qa.ims.model.InternRole;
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

        internRoleHistory.setId(resultSet.getObject("irh_id", UUID.class));
        internRoleHistory.setDeleted(resultSet.getBoolean("irh_is_deleted"));

        Timestamp startTime = resultSet.getTimestamp("start_time");
        if (startTime != null) {
            internRoleHistory.setStartTime(startTime.toLocalDateTime());
        }

        Timestamp endTime = resultSet.getTimestamp("end_time");
        if (endTime != null) {
            internRoleHistory.setEndTime(endTime.toLocalDateTime());
        }

        internRoleHistory.setCreatedAt(resultSet.getTimestamp("irh_created_at").toLocalDateTime());
        internRoleHistory.setUpdatedAt(resultSet.getTimestamp("irh_updated_at").toLocalDateTime());

        UUID internRoleId = resultSet.getObject("ir_id", UUID.class);
        if (internRoleId != null) {
            InternRole internRole = new InternRole();
            internRole.setId(internRoleId);
            internRole.setName(resultSet.getString("name"));
            internRole.setDeleted(resultSet.getBoolean("ir_is_deleted"));
            internRole.setCreatedAt(resultSet.getTimestamp("ir_created_at").toLocalDateTime());
            internRole.setUpdatedAt(resultSet.getTimestamp("ir_updated_at").toLocalDateTime());
            internRoleHistory.setInternRole(internRole);
        }

        return internRoleHistory;
    }
}
