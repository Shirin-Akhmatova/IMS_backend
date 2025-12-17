package kg.nurtelecom.qa.ims.mapper;

import kg.nurtelecom.qa.ims.model.Interview;
import org.springframework.jdbc.core.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.UUID;

public class InterviewRowMapper implements RowMapper<Interview> {

    @Override
    public Interview mapRow(ResultSet resultSet, int rowNum) throws SQLException {
        Interview interview = new Interview();

        interview.setId(resultSet.getObject("id", UUID.class));
        interview.setNote(resultSet.getString("note"));
        interview.setCame(resultSet.getBoolean("came"));
        interview.setInterviewScore(resultSet.getInt("interview_score"));
        interview.setDeleted(resultSet.getBoolean("is_deleted"));
        interview.setCreatedAt(resultSet.getTimestamp("created_at").toLocalDateTime());
        interview.setUpdatedAt(resultSet.getTimestamp("updated_at").toLocalDateTime());

        interview.setCandidateId(resultSet.getLong("candidate_id"));
        interview.setAppointmentInterviewId(resultSet.getLong("appointment_interview_id"));

        return interview;
    }
}
