package kg.nurtelecom.qa.ims.repository.impl;

import kg.nurtelecom.qa.ims.mapper.RoleRowMapper;
import kg.nurtelecom.qa.ims.model.Role;
import kg.nurtelecom.qa.ims.repository.RoleDao;
import kg.nurtelecom.qa.ims.util.SqlLoader;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public class RoleDaoImpl implements RoleDao {

    private static final Logger log = LoggerFactory.getLogger(RoleDaoImpl.class);
    private final JdbcClient jdbcClient;
    private final SqlLoader sqlLoader;

    public RoleDaoImpl(JdbcClient jdbcClient, SqlLoader sqlLoader) {
        this.jdbcClient = jdbcClient;
        this.sqlLoader = sqlLoader;
    }

    @Override
    public List<Role> findAll() {
        log.debug("[RoleDao] action=findAll - executing SQL");
        String sql = sqlLoader.load("sql/role/find_all.sql");
        return jdbcClient.sql(sql).query(new RoleRowMapper()).list();
    }

    @Override
    public Optional<Role> findById(UUID id) {
        log.debug("[RoleDao] action=findById - executing SQL, id={}", id);
        String sql = sqlLoader.load("sql/role/find_by_id.sql");
        return jdbcClient.sql(sql)
                .param("id", id)
                .query(new RoleRowMapper())
                .optional();
    }

    @Override
    public Role save(Role role) {
        log.debug("[RoleDao] action=save - executing SQL, username={}", role.getName());
        String sql = sqlLoader.load("sql/role/save.sql");
        UUID id = UUID.randomUUID();

        jdbcClient.sql(sql)
                .param("id", id)
                .param("name", role.getName())
                .update();

        role.setId(id);
        return role;
    }

    @Override
    public Role update(Role role) {
        log.debug("[RoleDao] action=update - executing SQL, id={}, username={}",
                role.getName(),role.getId());
        String sql = sqlLoader.load("sql/role/update.sql");

        jdbcClient.sql(sql)
                .param("name", role.getName())
                .param("id", role.getId())
                .update();

        return role;
    }

    @Override
    public void delete(UUID id) {
        log.debug("[RoleDao] action=delete - executing SQL, id={}", id);
        String sql = sqlLoader.load("sql/role/delete.sql");
        jdbcClient.sql(sql).param("id", id).update();
    }

    @Override
    public boolean existsById(UUID id) {
        log.debug("[RoleDao] action=existsById - executing SQL, id={}", id);
        String sql = sqlLoader.load("sql/role/exists_by_id.sql");
        Integer count = jdbcClient.sql(sql)
                .param("id", id)
                .query(Integer.class)
                .single();
        return count != null && count > 0;
    }

    @Override
    public boolean existsByRoleName(String name) {
        log.debug("[RoleDao] action=existsByRoleName - executing SQL, name={}", name);
        String sql = sqlLoader.load("sql/role/exists_by_role_name.sql");
        Integer count = jdbcClient.sql(sql)
                .param("name", name)
                .query(Integer.class)
                .single();
        return count != null && count > 0;
    }

    @Override
    public boolean existsByRoleNameAndIdNot(String name, UUID excludeId) {
        log.debug("[RoleDao] action=existsByRoleNameAndIdNot - executing SQL, name={}, excludeId={}",
                name, excludeId);
        String sql = sqlLoader.load("sql/role/exists_by_role_name_and_id_not.sql");
        Integer count = jdbcClient.sql(sql)
                .param("name", name)
                .param("exclude_id", excludeId)
                .query(Integer.class)
                .single();
        return count != null && count > 0;
    }
}