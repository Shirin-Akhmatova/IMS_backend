package kg.nurtelecom.qa.ims.mapper;

import kg.nurtelecom.qa.ims.model.AppointmentInterview;
import org.springframework.jdbc.core.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.UUID;

public class AppointmentInterviewRowMapper implements RowMapper<AppointmentInterview> {

    @Override
    public AppointmentInterview mapRow(ResultSet rs, int rowNum) throws SQLException {
        AppointmentInterview ai = new AppointmentInterview();

        ai.setId(rs.getObject("id", UUID.class));
        ai.setDeleted(rs.getObject("is_deleted", Boolean.class));

        Timestamp createdAt = rs.getTimestamp("created_at");
        ai.setCreatedAt(createdAt != null ? createdAt.toLocalDateTime() : null);

        Timestamp updatedAt = rs.getTimestamp("updated_at");
        ai.setUpdatedAt(updatedAt != null ? updatedAt.toLocalDateTime() : null);

        ai.setCandidateId(rs.getObject("candidate_id", UUID.class));
        ai.setNumberId(rs.getObject("number_id", UUID.class));

        return ai;
    }
}
