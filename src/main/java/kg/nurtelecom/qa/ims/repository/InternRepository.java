package kg.nurtelecom.qa.ims.repository;

import kg.nurtelecom.qa.ims.model.Intern;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class InternRepository {

    private final JdbcClient jdbc;

    private static final String BASE_SELECT = """
        SELECT id,
               excluded,
               current_score AS currentScore,
               black_list    AS blackList,
               is_deleted    AS deleted,
               created_at    AS createdAt,
               updated_at    AS updatedAt,
               candidate_id  AS candidateId,
               current_team_id AS currentTeamId,
               role_in_team_id AS roleInTeamId,
               department_id   AS departmentId
          FROM interns
          WHERE is_deleted = FALSE
        """;

    public InternRepository(JdbcClient jdbc) {
        this.jdbc = jdbc;
    }

    public List<Intern> findAll() {
        return jdbc.sql(BASE_SELECT)
                .query(Intern.class)
                .list();
    }

    public Optional<Intern> findById(Long id) {
        String sql = BASE_SELECT + " AND id = :id";
        return jdbc.sql(sql)
                .param("id", id)
                .query(Intern.class)
                .optional();
    }

    public List<Intern> findByCurrentTeamId(Long teamId) {
        String sql = BASE_SELECT + " AND current_team_id = :teamId";
        return jdbc.sql(sql)
                .param("teamId", teamId)
                .query(Intern.class)
                .list();
    }

    public void updateCurrentTeam(Long internId, Long teamId) {
        String sql = """
            UPDATE interns
               SET current_team_id = :teamId,
                   updated_at      = now()
             WHERE id = :internId
        """;
        jdbc.sql(sql)
                .param("teamId", teamId)
                .param("internId", internId)
                .update();
    }
}
