package kg.nurtelecom.qa.ims.repository;

import kg.nurtelecom.qa.ims.model.User;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class UserRepository {

    private final JdbcClient jdbcClient;

    public UserRepository(JdbcClient jdbcClient) { this.jdbcClient = jdbcClient; }

    public List<User> findAll() {
        String sql = """
                SELECT id,
                       first_name AS firstName,
                       last_name AS lastName,
                       username,
                       password,
                       is_active AS active,
                       is_deleted AS deleted,
                       created_at AS createdAt,
                       updated_at AS updatedAt,
                       role_id AS roleId
                FROM users
                WHERE is_deleted = FALSE
                """;
        return jdbcClient.sql(sql)
                .query(User.class)
                .list();
    }

    public Optional<User> findById(Long id) {
        String sql = """
                SELECT id,
                       first_name AS firstName,
                       last_name AS lastName,
                       username,
                       password,
                       is_active AS active,
                       is_deleted AS deleted,
                       created_at AS createdAt,
                       updated_at AS updatedAt,
                       role_id AS roleId
                FROM users
                WHERE id = :id AND is_deleted = FALSE
                """;
        return jdbcClient.sql(sql)
                .param("id", id)
                .query(User.class)
                .optional();
    }

    public Optional<User> findByUsername(String username) {
        String sql = """
                SELECT id,
                       first_name AS firstName,
                       last_name AS lastName,
                       username,
                       password,
                       is_active AS active,
                       is_deleted AS deleted,
                       created_at AS createdAt,
                       updated_at AS updatedAt,
                       role_id AS roleId
                FROM users
                WHERE username = :username AND is_deleted = FALSE
                """;
        return jdbcClient.sql(sql)
                .param("username", username)
                .query(User.class)
                .optional();
    }

    public User insert(User user) {
        String sql = """
                INSERT INTO users (first_name, last_name, username, password, is_active, is_deleted, role_id)
                VALUES (:firstName, :lastName, :username, :password, COALESCE(:active, TRUE), COALESCE(:deleted, FALSE), :roleId)
                RETURNING id,
                          first_name AS firstName,
                          last_name AS lastName,
                          username,
                          password,
                          is_active AS active,
                          is_deleted AS deleted,
                          created_at AS createdAt,
                          updated_at AS updatedAt,
                          role_id AS roleId
                """;
        return jdbcClient.sql(sql)
                .param("firstName", user.getFirstName())
                .param("lastName", user.getLastName())
                .param("username", user.getUsername())
                .param("password", user.getPassword())
                .param("active", user.getActive())
                .param("deleted", user.getDeleted())
                .param("roleId", user.getRoleId())
                .query(User.class)
                .single();
    }

    public User update(Long id, User user) {
        String sql = """
                UPDATE users
                SET first_name = :firstName,
                    last_name = :lastName,
                    username = :username,
                    password = :password,
                    is_active = COALESCE(:active, TRUE),
                    is_deleted = COALESCE(:deleted, FALSE),
                    role_id = :roleId,
                    updated_at = now()
                WHERE id = :id
                RETURNING id,
                          first_name AS firstName,
                          last_name AS lastName,
                          username,
                          password,
                          is_active AS active,
                          is_deleted AS deleted,
                          created_at AS createdAt,
                          updated_at AS updatedAt,
                          role_id AS roleId
                """;
        return jdbcClient.sql(sql)
                .param("id", id)
                .param("firstName", user.getFirstName())
                .param("lastName", user.getLastName())
                .param("username", user.getUsername())
                .param("password", user.getPassword())
                .param("active", user.getActive())
                .param("deleted", user.getDeleted())
                .param("roleId", user.getRoleId())
                .query(User.class)
                .single();
    }

    public void softDelete(Long id) {
        String sql = """
                UPDATE users
                SET is_deleted = TRUE,
                    updated_at = now()
                WHERE id = :id
                """;
        jdbcClient.sql(sql)
                .param("id", id)
                .update();
    }
}
