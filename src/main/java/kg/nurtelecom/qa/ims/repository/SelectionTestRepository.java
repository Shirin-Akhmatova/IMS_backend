package kg.nurtelecom.qa.ims.repository;

import kg.nurtelecom.qa.ims.model.SelectionTest;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public class SelectionTestRepository {

    private final JdbcClient jdbcClient;

    public SelectionTestRepository(JdbcClient jdbcClient) {
        this.jdbcClient = jdbcClient;
    }

    private static final String BASE_SELECT = """
            SELECT id,
                   start_test      AS startTest,
                   end_test        AS endTest,
                   duration_test   AS durationTest,
                   scores,
                   passed_test     AS passedTest,
                   is_deleted      AS deleted,
                   created_at      AS createdAt,
                   updated_at      AS updatedAt,
                   candidate_id    AS candidateId
            FROM selection_test
            """;

    public List<SelectionTest> findAll() {
        return jdbcClient.sql(BASE_SELECT)
                .query(SelectionTest.class)
                .list();
    }

    public Optional<SelectionTest> findById(UUID id) {
        String sql = BASE_SELECT + " WHERE id = :id";
        return jdbcClient.sql(sql)
                .param("id", id)
                .query(SelectionTest.class)
                .optional();
    }

    public SelectionTest insert(SelectionTest test) {
        String sql = """
                INSERT INTO selection_test (
                    start_test, end_test, duration_test, scores,
                    passed_test, is_deleted, candidate_id
                )
                VALUES (:startTest, :endTest, :durationTest, :scores,
                        COALESCE(:passedTest, FALSE),
                        COALESCE(:deleted, FALSE),
                        :candidateId)
                RETURNING id,
                          start_test    AS startTest,
                          end_test      AS endTest,
                          duration_test AS durationTest,
                          scores,
                          passed_test   AS passedTest,
                          is_deleted    AS deleted,
                          created_at    AS createdAt,
                          updated_at    AS updatedAt,
                          candidate_id  AS candidateId
                """;

        return jdbcClient.sql(sql)
                .param("startTest", test.getStartTest())
                .param("endTest", test.getEndTest())
                .param("durationTest", test.getDurationTest())
                .param("scores", test.getScores())
                .param("passedTest", test.getPassedTest())
                .param("deleted", test.getDeleted())
                .param("candidateId", test.getCandidateId())
                .query(SelectionTest.class)
                .single();
    }

    public SelectionTest update(UUID id, SelectionTest test) {
        String sql = """
                UPDATE selection_test
                SET start_test    = :startTest,
                    end_test      = :endTest,
                    duration_test = :durationTest,
                    scores        = :scores,
                    passed_test   = COALESCE(:passedTest, FALSE),
                    is_deleted    = COALESCE(:deleted, FALSE),
                    candidate_id  = :candidateId,
                    updated_at    = now()
                WHERE id = :id
                RETURNING id,
                          start_test    AS startTest,
                          end_test      AS endTest,
                          duration_test AS durationTest,
                          scores,
                          passed_test   AS passedTest,
                          is_deleted    AS deleted,
                          created_at    AS createdAt,
                          updated_at    AS updatedAt,
                          candidate_id  AS candidateId
                """;

        return jdbcClient.sql(sql)
                .param("id", id)
                .param("startTest", test.getStartTest())
                .param("endTest", test.getEndTest())
                .param("durationTest", test.getDurationTest())
                .param("scores", test.getScores())
                .param("passedTest", test.getPassedTest())
                .param("deleted", test.getDeleted())
                .param("candidateId", test.getCandidateId())
                .query(SelectionTest.class)
                .single();
    }

    public void softDelete(UUID id) {
        String sql = """
                UPDATE selection_test
                SET is_deleted = TRUE,
                    updated_at = now()
                WHERE id = :id
                """;

        jdbcClient.sql(sql)
                .param("id", id)
                .update();
    }
}
