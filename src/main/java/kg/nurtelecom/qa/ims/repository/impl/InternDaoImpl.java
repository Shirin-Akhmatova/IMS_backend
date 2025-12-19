package kg.nurtelecom.qa.ims.repository.impl;

import kg.nurtelecom.qa.ims.model.Intern;
import kg.nurtelecom.qa.ims.repository.InternDao;
import kg.nurtelecom.qa.ims.util.SqlLoader;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public class InternDaoImpl implements InternDao {

    private final JdbcClient jdbcClient;
    private final SqlLoader sqlLoader;

    public InternDaoImpl(JdbcClient jdbcClient, SqlLoader sqlLoader) {
        this.jdbcClient = jdbcClient;
        this.sqlLoader = sqlLoader;
    }

    // ================== FIND ==================

    @Override
    public List<Intern> findAll() {
        String sql = sqlLoader.load("sql/intern/find_all.sql");
        return jdbcClient.sql(sql)
                .query(Intern.class)
                .list();
    }

    @Override
    public Optional<Intern> findById(UUID id) {
        String sql = sqlLoader.load("sql/intern/find_by_id.sql");
        return jdbcClient.sql(sql)
                .param("id", id)
                .query(Intern.class)
                .optional();
    }

    // ================== SAVE ==================

    @Override
    public Intern save(Intern intern) {
        String sql = sqlLoader.load("sql/intern/insert.sql");

        return jdbcClient.sql(sql)
                .param("candidateId", intern.getCandidateId())
                .param("currentTeamId", intern.getCurrentTeamId())
                .param("roleInTeamId", intern.getRoleInTeamId())
                .param("departmentId", intern.getDepartmentId())
                .param("currentScore", intern.getCurrentScore())
                .query(Intern.class)
                .single();
    }

    // ================== UPDATE ==================

    @Override
    public Intern update(Intern intern) {
        String sql = sqlLoader.load("sql/intern/update.sql");

        jdbcClient.sql(sql)
                .param("id", intern.getId())
                .param("excluded", intern.isExcluded())
                .param("blackList", intern.isBlackList())
                .param("currentScore", intern.getCurrentScore())
                .update();

        return intern;
    }

    @Override
    public void updateTeam(UUID internId, UUID teamId) {
        String sql = sqlLoader.load("sql/intern/update_team.sql");

        jdbcClient.sql(sql)
                .param("id", internId)
                .param("teamId", teamId)
                .update();
    }

    // ================== DELETE (soft) ==================

    @Override
    public void delete(UUID id) {
        String sql = sqlLoader.load("sql/intern/delete.sql");

        jdbcClient.sql(sql)
                .param("id", id)
                .update();
    }
}
