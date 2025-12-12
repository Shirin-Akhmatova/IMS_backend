package kg.nurtelecom.qa.ims.repository;

import kg.nurtelecom.qa.ims.model.Role;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class RoleRepository {

    private final JdbcClient jdbcClient;

    public RoleRepository(JdbcClient jdbcClient) { this.jdbcClient = jdbcClient; }

    public List<Role> findAll() {
        String sql = """
                SELECT id,
                       name,
                       is_deleted AS deleted,
                       created_at AS createdAt,
                       updated_at AS updatedAt
                FROM roles
                WHERE is_deleted = FALSE
                """;
        return jdbcClient.sql(sql)
                .query(Role.class)
                .list();
    }

    public Optional<Role> findById(Long id) {
        String sql = """
                SELECT id,
                       name,
                       is_deleted AS deleted,
                       created_at AS createdAt,
                       updated_at AS updatedAt
                FROM roles
                WHERE id = :id AND is_deleted = FALSE
                """;
        return jdbcClient.sql(sql)
                .param("id", id)
                .query(Role.class)
                .optional();
    }

    public Role insert(Role role) {
        String sql = """
                INSERT INTO roles (name, is_deleted)
                VALUES (:name, COALESCE(:deleted, FALSE))
                RETURNING id,
                          name,
                          is_deleted AS deleted,
                          created_at AS createdAt,
                          updated_at AS updatedAt
                """;
        return jdbcClient.sql(sql)
                .param("name", role.getName())
                .param("deleted", role.getDeleted())
                .query(Role.class)
                .single();
    }

    public Role update(Long id, Role role) {
        String sql = """
                UPDATE roles
                SET name = :name,
                    is_deleted = COALESCE(:deleted, FALSE),
                    updated_at = now()
                WHERE id = :id
                RETURNING id,
                          name,
                          is_deleted AS deleted,
                          created_at AS createdAt,
                          updated_at AS updatedAt
                """;
        return jdbcClient.sql(sql)
                .param("id", id)
                .param("name", role.getName())
                .param("deleted", role.getDeleted())
                .query(Role.class)
                .single();
    }

    public void softDelete(Long id) {
        String sql = """
                UPDATE roles
                SET is_deleted = TRUE,
                    updated_at = now()
                WHERE id = :id
                """;
        jdbcClient.sql(sql)
                .param("id", id)
                .update();
    }
}
