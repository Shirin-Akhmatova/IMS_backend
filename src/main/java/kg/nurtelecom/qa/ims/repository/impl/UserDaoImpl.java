package kg.nurtelecom.qa.ims.repository.impl;

import kg.nurtelecom.qa.ims.model.User;
import kg.nurtelecom.qa.ims.repository.UserDao;
import kg.nurtelecom.qa.ims.util.SqlLoader;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public class UserDaoImpl implements UserDao {

    private final JdbcClient jdbcClient;
    private final SqlLoader sqlLoader;

    public UserDaoImpl(JdbcClient jdbcClient, SqlLoader sqlLoader) {
        this.jdbcClient = jdbcClient;
        this.sqlLoader = sqlLoader;
    }

    @Override
    public List<User> findAll() {
        String sql = sqlLoader.load("sql/user/find_all.sql");
        return jdbcClient.sql(sql).query(User.class).list();
    }

    @Override
    public Optional<User> findById(UUID id) {
        String sql = sqlLoader.load("sql/user/find_by_id.sql");
        return jdbcClient.sql(sql)
                .param("id", id)
                .query(User.class)
                .optional();
    }

    @Override
    public User save(User user) {
        String sql = sqlLoader.load("sql/user/save.sql");
        UUID id = UUID.randomUUID();

        jdbcClient.sql(sql)
                .param("id", id)
                .param("first_name", user.getFirstName())
                .param("last_name", user.getLastName())
                .param("username", user.getUsername())
                .param("password", user.getPassword())
                .param("active", user.isActive())
                .param("role_id", user.getRoleId())
                .update();

        user.setId(id);
        return user;
    }

    @Override
    public User update(User user) {
        String sql = sqlLoader.load("sql/user/update.sql");

        jdbcClient.sql(sql)
                .param("first_name", user.getFirstName())
                .param("last_name", user.getLastName())
                .param("username", user.getUsername())
                .param("password", user.getPassword())
                .param("active", user.isActive())
                .param("role_id", user.getRoleId())
                .param("id", user.getId())
                .update();

        return user;
    }

    @Override
    public void delete(UUID id) {
        String sql = sqlLoader.load("sql/user/delete.sql");
        jdbcClient.sql(sql).param("id", id).update();
    }
}