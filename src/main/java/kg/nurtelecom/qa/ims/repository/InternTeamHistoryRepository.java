package kg.nurtelecom.qa.ims.repository;

import kg.nurtelecom.qa.ims.model.InternTeamHistory;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class InternTeamHistoryRepository {

    private final JdbcClient jdbc;

    private static final String BASE_SELECT = """
        SELECT id,
               start_time AS startTime,
               end_time   AS endTime,
               is_deleted AS deleted,
               created_at AS createdAt,
               updated_at AS updatedAt,
               intern_id  AS internId,
               team_id    AS teamId
          FROM intern_team_history
         WHERE is_deleted = FALSE
        """;

    public InternTeamHistoryRepository(JdbcClient jdbc) {
        this.jdbc = jdbc;
    }

    public List<InternTeamHistory> findByInternId(Long internId) {
        String sql = BASE_SELECT + " AND intern_id = :internId ORDER BY start_time DESC";
        return jdbc.sql(sql)
                .param("internId", internId)
                .query(InternTeamHistory.class)
                .list();
    }

    public void closeActive(Long internId) {
        String sql = """
            UPDATE intern_team_history
               SET end_time   = now(),
                   updated_at = now()
             WHERE intern_id = :internId
               AND end_time IS NULL
               AND is_deleted = FALSE
        """;

        jdbc.sql(sql)
                .param("internId", internId)
                .update();
    }

    public void insert(Long internId, Long teamId) {
        String sql = """
            INSERT INTO intern_team_history (
                start_time, is_deleted, intern_id, team_id
            ) VALUES (now(), FALSE, :internId, :teamId)
        """;

        jdbc.sql(sql)
                .param("internId", internId)
                .param("teamId", teamId)
                .update();
    }
}
