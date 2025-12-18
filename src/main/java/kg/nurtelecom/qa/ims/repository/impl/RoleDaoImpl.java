package kg.nurtelecom.qa.ims.repository.impl;

import kg.nurtelecom.qa.ims.model.Role;
import kg.nurtelecom.qa.ims.repository.RoleDao;
import kg.nurtelecom.qa.ims.util.SqlLoader;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public class RoleDaoImpl implements RoleDao {

    private final JdbcClient jdbcClient;
    private final SqlLoader sqlLoader;

    public RoleDaoImpl(JdbcClient jdbcClient, SqlLoader sqlLoader) {
        this.jdbcClient = jdbcClient;
        this.sqlLoader = sqlLoader;
    }

    @Override
    public List<Role> findAll() {
        String sql = sqlLoader.load("sql/role/find_all.sql");
        return jdbcClient.sql(sql).query(Role.class).list();
    }

    @Override
    public Optional<Role> findById(UUID id) {
        String sql = sqlLoader.load("sql/role/find_by_id.sql");
        return jdbcClient.sql(sql)
                .param("id", id)
                .query(Role.class)
                .optional();
    }

    @Override
    public Role save(Role role) {
        String sql = sqlLoader.load("sql/role/save.sql");
        UUID id = UUID.randomUUID();

        jdbcClient.sql(sql)
                .param("id", id)
                .param("name", role.getRoleName())
                .update();

        role.setId(id);
        return role;
    }

    @Override
    public Role update(Role role) {
        String sql = sqlLoader.load("sql/role/update.sql");

        jdbcClient.sql(sql)
                .param("name", role.getRoleName())
                .param("id", role.getId())
                .update();

        return role;
    }

    @Override
    public void delete(UUID id) {
        String sql = sqlLoader.load("sql/role/delete.sql");
        jdbcClient.sql(sql).param("id", id).update();
    }
}