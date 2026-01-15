package kg.nurtelecom.qa.ims.repository.impl;

import kg.nurtelecom.qa.ims.mapper.InternRoleHistoryRowMapper;
import kg.nurtelecom.qa.ims.model.InternRoleHistory;
import kg.nurtelecom.qa.ims.repository.InternRoleHistoryDao;
import kg.nurtelecom.qa.ims.util.SqlLoader;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public class InternRoleHistoryDaoImpl implements InternRoleHistoryDao {

    private final JdbcClient jdbcClient;
    private final SqlLoader sqlLoader;

    public InternRoleHistoryDaoImpl(JdbcClient jdbcClient, SqlLoader sqlLoader) {
        this.jdbcClient = jdbcClient;
        this.sqlLoader = sqlLoader;
    }

    @Override
    public List<InternRoleHistory> findAll() {
        String sql = sqlLoader.load("sql/intern_role_history/find_all.sql");

        return jdbcClient.sql(sql)
                .query(new InternRoleHistoryRowMapper())
                .list();
    }

    @Override
    public Optional<InternRoleHistory> findById(UUID id) {
        String sql = sqlLoader.load("sql/intern_role_history/find_by_id.sql");

        return jdbcClient.sql(sql)
                .param("id", id)
                .query(new InternRoleHistoryRowMapper())
                .optional();
    }

    @Override
    public List<InternRoleHistory> findByInternId(UUID internId) {
        String sql = sqlLoader.load("sql/intern_role_history/find_by_intern_id.sql");

        return jdbcClient.sql(sql)
                .param("internId", internId)
                .query(new InternRoleHistoryRowMapper())
                .list();
    }

    @Override
    public Optional<InternRoleHistory> findCurrentRoleByInternId(UUID internId) {
        String sql = sqlLoader.load("sql/intern_role_history/find_current_role.sql");

        return jdbcClient.sql(sql)
                .param("internId", internId)
                .query(new InternRoleHistoryRowMapper())
                .optional();
    }

    @Override
    public InternRoleHistory save(InternRoleHistory internRoleHistory) {
        String sql = sqlLoader.load("sql/intern_role_history/save.sql");

        LocalDateTime now = LocalDateTime.now();
        UUID id = UUID.randomUUID();

        jdbcClient.sql(sql)
                .param("id", id)
                .param("startTime", internRoleHistory.getStartTime())
                .param("endTime", internRoleHistory.getEndTime())
                .param("isDeleted", false)
                .param("createdAt", now)
                .param("updatedAt", now)
                .param("internId", internRoleHistory.getIntern().getId())
                .param("internRoleId", internRoleHistory.getInternRole().getId())
                .update();

        internRoleHistory.setId(id);
        internRoleHistory.setCreatedAt(now);
        internRoleHistory.setUpdatedAt(now);
        internRoleHistory.setDeleted(false);

        return internRoleHistory;
    }

    @Override
    public InternRoleHistory update(InternRoleHistory internRoleHistory) {
        String sql =  sqlLoader.load("sql/intern_role_history/update.sql");
        LocalDateTime now = LocalDateTime.now();

        int rowsAffected = jdbcClient.sql(sql)
                .param("startTime", internRoleHistory.getStartTime())
                .param("endTime", internRoleHistory.getEndTime())
                .param("updatedAt", now)
                .param("id", internRoleHistory.getId())
                .update();

        if (rowsAffected == 0) {
            throw new RuntimeException("Intern role history not found or already deleted: " + internRoleHistory.getId());
        }

        internRoleHistory.setUpdatedAt(now);
        return internRoleHistory;
    }

    @Override
    public void deleteById(UUID id) {
        String sql = sqlLoader.load("sql/intern_role_history/delete_by_id.sql");

        int rowsAffected = jdbcClient.sql(sql)
                .param("updatedAt", LocalDateTime.now())
                .param("id", id)
                .update();

        if (rowsAffected == 0) {
            throw new RuntimeException("Intern role history not found or already deleted: " + id);

        }
    }
}
