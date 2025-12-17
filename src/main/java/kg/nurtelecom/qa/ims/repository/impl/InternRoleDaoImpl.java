package kg.nurtelecom.qa.ims.repository.impl;

import kg.nurtelecom.qa.ims.mapper.InternRoleRowMapper;
import kg.nurtelecom.qa.ims.model.InternRole;
import kg.nurtelecom.qa.ims.repository.InternRoleDao;
import kg.nurtelecom.qa.ims.util.SqlLoader;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public class InternRoleDaoImpl implements InternRoleDao {

    private final JdbcClient jdbcClient;
    private final SqlLoader sqlLoader;

    public InternRoleDaoImpl(JdbcClient jdbcClient, SqlLoader sqlLoader) {
        this.jdbcClient = jdbcClient;
        this.sqlLoader = sqlLoader;
    }


    @Override
    public List<InternRole> findAll() {
        String sql = sqlLoader.load("sql/intern_role/find_all.sql");

        return jdbcClient.sql(sql)
                .query(new InternRoleRowMapper())
                .list();
    }


    @Override
    public Optional<InternRole> findById(UUID id) {
        String sql = sqlLoader.load("sql/intern_role/find_by_id.sql");

        return jdbcClient.sql(sql)
                .param("id", id)
                .query(new InternRoleRowMapper())
                .optional();
    }


    @Override
    public InternRole save(InternRole internRole) {
        String sql = sqlLoader.load("sql/intern_role/save.sql");

        LocalDateTime now = LocalDateTime.now();
        UUID id = UUID.randomUUID();

        jdbcClient.sql(sql)
                .param("id", id)
                .param("name", internRole.getName())
                .param("is_deleted", false)
                .param("created_at", now)
                .param("updated_at", now)
                .update();


        internRole.setId(id);
        internRole.setCreatedAt(now);
        internRole.setUpdatedAt(now);
        internRole.setDeleted(false);

        return internRole;
    }


    @Override
    public InternRole update(InternRole internRole) {
        String sql = sqlLoader.load("sql/intern_role/update.sql");

        LocalDateTime now = LocalDateTime.now();

        int rowsAffected = jdbcClient.sql(sql)
                .param("name", internRole.getName())
                .param("updatedAt", now)
                .param("id", internRole.getId())
                .update();

        if (rowsAffected == 0) {
            throw new RuntimeException("Intern role not found or already deleted: " + internRole.getId());
        }

        internRole.setUpdatedAt(now);
        return internRole;

    }


    @Override
    public void deleteById(UUID id) {
        String sql = sqlLoader.load("sql/intern_role/delete_by_id.sql");

        int rowsAffected = jdbcClient.sql(sql)
                .param("updatedAt", LocalDateTime.now())
                .param("id", id)
                .update();

        if (rowsAffected == 0) {
            throw new RuntimeException("Intern role not found or already deleted: " + id);
        }
    }
}
