package kg.nurtelecom.qa.ims.repository.impl;

import kg.nurtelecom.qa.ims.mapper.UserRowMapper;
import kg.nurtelecom.qa.ims.model.User;
import kg.nurtelecom.qa.ims.repository.UserDao;
import kg.nurtelecom.qa.ims.util.SqlLoader;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public class UserDaoImpl implements UserDao {

    private static final Logger log = LoggerFactory.getLogger(UserDaoImpl.class);
    private final JdbcClient jdbcClient;
    private final SqlLoader sqlLoader;

    public UserDaoImpl(JdbcClient jdbcClient, SqlLoader sqlLoader) {
        this.jdbcClient = jdbcClient;
        this.sqlLoader = sqlLoader;
    }

    @Override
    public List<User> findAll() {
        log.debug("[UserDao] action=findAll - executing SQL");
        String sql = sqlLoader.load("sql/user/find_all.sql");
        return jdbcClient.sql(sql).query(new UserRowMapper()).list();
    }

    @Override
    public Optional<User> findById(UUID id) {
        log.debug("[UserDao] action=findById - executing SQL, id={}", id);
        String sql = sqlLoader.load("sql/user/find_by_id.sql");
        return jdbcClient.sql(sql)
                .param("id", id)
                .query(new UserRowMapper())
                .optional();
    }

    @Override
    public Optional<User> findByUsername(String username) {
        log.debug("[UserDao] action=findByUsername - executing SQL, username={}", username);
        String sql = sqlLoader.load("sql/user/find_by_username.sql");
        return jdbcClient.sql(sql)
                .param("username", username)
                .query(new UserRowMapper())
                .optional();
    }

    @Override
    public User save(User user) {
        log.debug("[UserDao] action=save - executing SQL, username={}", user.getUsername());
        String sql = sqlLoader.load("sql/user/save.sql");
        UUID id = UUID.randomUUID();

        jdbcClient.sql(sql)
                .param("id", id)
                .param("first_name", user.getFirstName())
                .param("last_name", user.getLastName())
                .param("username", user.getUsername())
                .param("password", user.getPassword())
                .param("active", user.isActive())
                .param("role_id", user.getRole() != null ? user.getRole().getId() : null)
                .update();

        user.setId(id);
        return user;
    }

    @Override
    public User update(User user) {
        log.debug("[UserDao] action=update - executing SQL, id={}, username={}",
                user.getId(), user.getUsername());
        String sql = sqlLoader.load("sql/user/update.sql");

        jdbcClient.sql(sql)
                .param("first_name", user.getFirstName())
                .param("last_name", user.getLastName())
                .param("username", user.getUsername())
                .param("password", user.getPassword())
                .param("active", user.isActive())
                .param("role_id", user.getRole() != null ? user.getRole().getId() : null)
                .param("id", user.getId())
                .update();

        return user;
    }

    @Override
    public void delete(UUID id) {
        log.debug("[UserDao] action=delete - executing SQL, id={}", id);
        String sql = sqlLoader.load("sql/user/delete.sql");
        jdbcClient.sql(sql).param("id", id).update();
    }

    @Override
    public boolean existsById(UUID id) {
        log.debug("[UserDao] action=existsById - executing SQL, id={}", id);
        String sql = sqlLoader.load("sql/user/exists_by_id.sql");
        Integer count = jdbcClient.sql(sql)
                .param("id", id)
                .query(Integer.class)
                .single();
        return count != null && count > 0;
    }

    @Override
    public boolean existsByUsername(String username) {
        log.debug("[UserDao] action=existsByUsername - executing SQL, username={}", username);
        String sql = sqlLoader.load("sql/user/exists_by_username.sql");
        Integer count = jdbcClient.sql(sql)
                .param("username", username)
                .query(Integer.class)
                .single();
        return count != null && count > 0;
    }

    @Override
    public boolean existsByUsernameAndIdNot(String username, UUID excludeId) {
        log.debug("[UserDao] action=existsByUsernameAndIdNot - executing SQL, username={}, excludeId={}",
                username, excludeId);
        String sql = sqlLoader.load("sql/user/exists_by_username_and_id_not.sql");
        Integer count = jdbcClient.sql(sql)
                .param("username", username)
                .param("exclude_id", excludeId)
                .query(Integer.class)
                .single();
        return count != null && count > 0;
    }
}