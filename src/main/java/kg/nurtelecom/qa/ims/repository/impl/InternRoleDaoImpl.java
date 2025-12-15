package kg.nurtelecom.qa.ims.repository.impl;

import kg.nurtelecom.qa.ims.mapper.InternRoleRowMapper;
import kg.nurtelecom.qa.ims.model.InternRole;
import kg.nurtelecom.qa.ims.repository.InternRoleDao;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public class InternRoleDaoImpl implements InternRoleDao {

    private final JdbcClient jdbcClient;

    public InternRoleDaoImpl(JdbcClient jdbcClient) {
        this.jdbcClient = jdbcClient;
    }

    @Override
    public InternRole save(InternRole internRole) {
        String sql = """
                INSERT INTO intern_roles (name, is_deleted, created_at, updated_at)
                VALUES (:name, :is_deleted, :created_at, :updated_at)
                """;

        LocalDateTime now = LocalDateTime.now();
        KeyHolder keyHolder = new GeneratedKeyHolder();

        jdbcClient.sql(sql)
                .param("name", internRole.getName())
                .param("is_deleted", false)
                .param("created_at", now)
                .param("updated_at", now)
                .update(keyHolder, new String[]{"id"});


        Long generatedId = keyHolder.getKeyAs(Long.class);
        internRole.setId(generatedId);
        internRole.setCreatedAt(now);
        internRole.setUpdatedAt(now);
        internRole.setDeleted(false);

        return internRole;
    }

    @Override
    public Optional<InternRole> findById(Long id) {
        String sql = """
                SELECT id, name, is_deleted, created_at, updated_at
                FROM intern_roles
                WHERE id = :id AND is_deleted = false
                """;
        return jdbcClient.sql(sql)
                .param("id", id)
                .query(new InternRoleRowMapper())
                .optional();
    }

    @Override
    public List<InternRole> findAll() {
        String sql = """
                SELECT * FROM intern_roles
                WHERE is_deleted = false
                ORDER BY name
                """;

        return jdbcClient.sql(sql)
                .query(new InternRoleRowMapper())
                .list();
    }

    @Override
    public InternRole update(InternRole internRole) {
        String sql = """
                UPDATE intern_roles
                SET name = :name, updated_at = :updatedAt
                WHERE id = :id AND is_deleted = false
                """;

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
    public void deleteById(Long id) {
        String sql = """
                UPDATE intern_roles
                SET is_deleted = true, updated_at = :updatedAt
                WHERE id = :id AND is_deleted = false
                """;

        int rowsAffected = jdbcClient.sql(sql)
                .param("updatedAt", LocalDateTime.now())
                .param("id", id)
                .update();

        if (rowsAffected == 0) {
            throw new RuntimeException("Intern role not found or already deleted: " + id);
        }
    }
}
