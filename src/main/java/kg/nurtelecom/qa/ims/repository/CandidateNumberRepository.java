package kg.nurtelecom.qa.ims.repository;

import kg.nurtelecom.qa.ims.model.CandidateNumber;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class CandidateNumberRepository {

    private final JdbcClient jdbcClient;

    public CandidateNumberRepository(JdbcClient jdbcClient) {
        this.jdbcClient = jdbcClient;
    }

    public List<CandidateNumber> findAll() {
        String sql = """
                SELECT id,
                       number,
                       date_time AS dateTime,
                       is_deleted AS deleted,
                       created_at AS createdAt,
                       updated_at AS updatedAt
                FROM candidate_number
                """;

        return jdbcClient.sql(sql)
                .query(CandidateNumber.class)
                .list();
    }

    public Optional<CandidateNumber> findById(Long id) {
        String sql = """
                SELECT id,
                       number,
                       date_time AS dateTime,
                       is_deleted AS deleted,
                       created_at AS createdAt,
                       updated_at AS updatedAt
                FROM candidate_number
                WHERE id = :id
                """;

        return jdbcClient.sql(sql)
                .param("id", id)
                .query(CandidateNumber.class)
                .optional();
    }

    public CandidateNumber insert(CandidateNumber number) {
        String sql = """
                INSERT INTO candidate_number (number, date_time, is_deleted)
                VALUES (:number, :dateTime, COALESCE(:deleted, FALSE))
                RETURNING id,
                          number,
                          date_time AS dateTime,
                          is_deleted AS deleted,
                          created_at AS createdAt,
                          updated_at AS updatedAt
                """;

        return jdbcClient.sql(sql)
                .param("number", number.getNumber())
                .param("dateTime", number.getDateTime())
                .param("deleted", number.getDeleted())
                .query(CandidateNumber.class)
                .single();
    }

    public CandidateNumber update(Long id, CandidateNumber number) {
        String sql = """
                UPDATE candidate_number
                SET number    = :number,
                    date_time = :dateTime,
                    is_deleted = COALESCE(:deleted, FALSE),
                    updated_at = now()
                WHERE id = :id
                RETURNING id,
                          number,
                          date_time AS dateTime,
                          is_deleted AS deleted,
                          created_at AS createdAt,
                          updated_at AS updatedAt
                """;

        return jdbcClient.sql(sql)
                .param("id", id)
                .param("number", number.getNumber())
                .param("dateTime", number.getDateTime())
                .param("deleted", number.getDeleted())
                .query(CandidateNumber.class)
                .single();
    }

    // мягкое удаление
    public void softDelete(Long id) {
        String sql = """
                UPDATE candidate_number
                SET is_deleted = TRUE,
                    updated_at = now()
                WHERE id = :id
                """;

        jdbcClient.sql(sql)
                .param("id", id)
                .update();
    }
}
