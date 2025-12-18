package kg.nurtelecom.qa.ims.repository;

import kg.nurtelecom.qa.ims.model.AppointmentInterview;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public class AppointmentInterviewRepository {

    private final JdbcClient jdbcClient;

    public AppointmentInterviewRepository(JdbcClient jdbcClient) {
        this.jdbcClient = jdbcClient;
    }

    private static final String BASE_SELECT = """
            SELECT id,
                   is_deleted   AS deleted,
                   created_at   AS createdAt,
                   updated_at   AS updatedAt,
                   candidate_id AS candidateId,
                   number_id    AS numberId
            FROM appointment_interview
            """;

    public List<AppointmentInterview> findAll() {
        return jdbcClient.sql(BASE_SELECT)
                .query(AppointmentInterview.class)
                .list();
    }

    public Optional<AppointmentInterview> findById(UUID id) {
        String sql = BASE_SELECT + " WHERE id = :id";
        return jdbcClient.sql(sql)
                .param("id", id)
                .query(AppointmentInterview.class)
                .optional();
    }

    public AppointmentInterview insert(AppointmentInterview app) {
        String sql = """
                INSERT INTO appointment_interview (
                    is_deleted, candidate_id, number_id
                )
                VALUES (COALESCE(:deleted, FALSE), :candidateId, :numberId)
                RETURNING id,
                          is_deleted   AS deleted,
                          created_at   AS createdAt,
                          updated_at   AS updatedAt,
                          candidate_id AS candidateId,
                          number_id    AS numberId
                """;

        return jdbcClient.sql(sql)
                .param("deleted", app.getDeleted())
                .param("candidateId", app.getCandidateId())
                .param("numberId", app.getNumberId())
                .query(AppointmentInterview.class)
                .single();
    }

    public AppointmentInterview update(UUID id, AppointmentInterview app) {
        String sql = """
                UPDATE appointment_interview
                SET is_deleted   = COALESCE(:deleted, FALSE),
                    candidate_id = :candidateId,
                    number_id    = :numberId,
                    updated_at   = now()
                WHERE id = :id
                RETURNING id,
                          is_deleted   AS deleted,
                          created_at   AS createdAt,
                          updated_at   AS updatedAt,
                          candidate_id AS candidateId,
                          number_id    AS numberId
                """;

        return jdbcClient.sql(sql)
                .param("id", id)
                .param("deleted", app.getDeleted())
                .param("candidateId", app.getCandidateId())
                .param("numberId", app.getNumberId())
                .query(AppointmentInterview.class)
                .single();
    }

    public void softDelete(UUID id) {
        String sql = """
                UPDATE appointment_interview
                SET is_deleted = TRUE,
                    updated_at = now()
                WHERE id = :id
                """;

        jdbcClient.sql(sql)
                .param("id", id)
                .update();
    }
}
