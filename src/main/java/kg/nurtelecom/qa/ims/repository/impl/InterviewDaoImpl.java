package kg.nurtelecom.qa.ims.repository.impl;

import kg.nurtelecom.qa.ims.mapper.InterviewRowMapper;
import kg.nurtelecom.qa.ims.model.Interview;
import kg.nurtelecom.qa.ims.repository.InterviewDao;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public class InterviewDaoImpl implements InterviewDao {

    private final JdbcClient jdbcClient;

    public InterviewDaoImpl(JdbcClient jdbcClient){
        this.jdbcClient = jdbcClient;
    }


    @Override
    public Interview save(Interview interview) {
        String sql = """
                INSERT INTO interviews (note, came, interview_score, is_deleted,
                created_at, updated_at, candidate_id, appointment_interview_id)
                VALUES (:note, :came, :score, :isDeleted, :createdAt, :updatedAt, :candidateId, :appointmentId)
                """;

        LocalDateTime now = LocalDateTime.now();
        KeyHolder keyHolder = new GeneratedKeyHolder();

        jdbcClient.sql(sql)
                .param("note", interview.getNote())
                .param("came", interview.getCame())
                .param("score", interview.getInterviewScore())
                .param("isDeleted", false)
                .param("createdAt", now)
                .param("updatedAt", now)
                .param("candidateId", interview.getCandidateId())
                .param("appointmentId", interview.getAppointmentInterviewId())
                .update(keyHolder);

        Long generatedId = keyHolder.getKeyAs(Long.class);
        interview.setId(generatedId);
        interview.setCreatedAt(now);
        interview.setUpdatedAt(now);
        interview.setDeleted(false);

        return interview;
    }

    @Override
    public Optional<Interview> findById(Long id) {
        String sql = """
                SELECT * FROM interviews
                 WHERE id = :id AND is_deleted = false
                """;
        return jdbcClient.sql(sql)
                .param("id", id)
                .query(new InterviewRowMapper())
                .optional();
    }

    @Override
    public List<Interview> findAll() {
        String sql = """
                SELECT * FROM interviews
                WHERE is_deleted = false
                ORDER BY created_at DESC
                """;
        return jdbcClient.sql(sql)
                .query(new InterviewRowMapper())
                .list();
    }

    @Override
    public List<Interview> findByCandidateId(Long candidateId) {
        String sql = """
                SELECT * FROM interviews
                WHERE candidate_id = :candidateId AND is_deleted = false
                ORDER BY created_at DESC
                """;
        return jdbcClient.sql(sql)
                .param("candidateId", candidateId)
                .query(new InterviewRowMapper())
                .list();
    }

    @Override
    public List<Interview> findByAppointmentInterviewId(Long appointmentInterviewId) {
        String sql = """
                SELECT * FROM interviews
                WHERE appointment_interview_id = :appointmentId AND is_deleted = false
                ORDER BY created_at DESC
                """;
        return jdbcClient.sql(sql)
                .param("appointmentId", appointmentInterviewId)
                .query(new InterviewRowMapper())
                .list();
    }

    @Override
    public Interview update(Interview interview) {
        String sql = """
                UPDATE interviews
                SET note = :note, came = :came, interview_score = :score, updated_at = :updatedAt
                WHERE id = :id AND is_deleted = false
                """;

        LocalDateTime now = LocalDateTime.now();

        int rowsAffected = jdbcClient.sql(sql)
                .param("note", interview.getNote())
                .param("came", interview.getCame())
                .param("score", interview.getInterviewScore())
                .param("updatedAt", now)
                .param("id", interview.getId())
                .update();

        if (rowsAffected == 0) {
            throw new RuntimeException("Interview not found or already deleted: " + interview.getId());
        }

        interview.setUpdatedAt(now);
        return interview;
    }

    @Override
    public void deleteById(Long id) {
        String sql = """
                UPDATE interviews
                SET is_deleted = true, updated_at = :updated_at
                WHERE id = :id AND is_deleted = false
                """;
        LocalDateTime now = LocalDateTime.now();

        int rowsAffected = jdbcClient.sql(sql)
                .param("updated_at", now)
                .param("id", id)
                .update();

        if (rowsAffected == 0) {
            throw new RuntimeException("Interview not found or already deleted: " + id);
}
    }
}
