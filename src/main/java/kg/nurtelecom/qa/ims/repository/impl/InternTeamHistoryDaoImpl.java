package kg.nurtelecom.qa.ims.repository.impl;

import kg.nurtelecom.qa.ims.repository.InternTeamHistoryDao;
import kg.nurtelecom.qa.ims.util.SqlLoader;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;

import java.util.UUID;
@Repository
public class InternTeamHistoryDaoImpl implements InternTeamHistoryDao {

    private final JdbcClient jdbc;
    private final SqlLoader sqlLoader;

    public InternTeamHistoryDaoImpl(JdbcClient jdbc, SqlLoader sqlLoader) {
        this.jdbc = jdbc;
        this.sqlLoader = sqlLoader;
    }

    @Override
    public int closeActive(UUID internId) {
        return jdbc.sql(sqlLoader.load("sql/intern_team_history/close_active.sql"))
                .param("internId", internId)
                .update();
    }

    @Override
    public boolean save(UUID internId, UUID teamId) {
        int inserted = jdbc.sql(sqlLoader.load("sql/intern_team_history/insert.sql"))
                .param("internId", internId)
                .param("teamId", teamId)
                .update();

        return inserted > 0;
    }
}
