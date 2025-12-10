package kg.nurtelecom.qa.ims.repository;

import kg.nurtelecom.qa.ims.model.CurriculumDepartment;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class CurriculumDepartmentRepository {

    private final JdbcClient jdbcClient;

    public CurriculumDepartmentRepository(JdbcClient jdbcClient) {
        this.jdbcClient = jdbcClient;
    }

    private static final String BASE_SELECT = """
            SELECT id,
                   name,
                   is_deleted   AS deleted,
                   created_at   AS createdAt,
                   updated_at   AS updatedAt
            FROM curriculum_department
            """;

    public List<CurriculumDepartment> findAll() {
        return jdbcClient.sql(BASE_SELECT)
                .query(CurriculumDepartment.class)
                .list();
    }

    public Optional<CurriculumDepartment> findById(Long id) {
        String sql = BASE_SELECT + " WHERE id = :id";
        return jdbcClient.sql(sql)
                .param("id", id)
                .query(CurriculumDepartment.class)
                .optional();
    }

    public CurriculumDepartment insert(CurriculumDepartment department) {
        String sql = """
                INSERT INTO curriculum_department (
                    name, is_deleted
                )
                VALUES (:name, COALESCE(:deleted, FALSE))
                RETURNING id,
                          name,
                          is_deleted   AS deleted,
                          created_at   AS createdAt,
                          updated_at   AS updatedAt
                """;

        return jdbcClient.sql(sql)
                .param("name", department.getName())
                .param("deleted", department.getDeleted())
                .query(CurriculumDepartment.class)
                .single();
    }

    public CurriculumDepartment update(Long id, CurriculumDepartment department) {
        String sql = """
                UPDATE curriculum_department
                SET name       = :name,
                    is_deleted = COALESCE(:deleted, FALSE),
                    updated_at = now()
                WHERE id = :id
                RETURNING id,
                          name,
                          is_deleted   AS deleted,
                          created_at   AS createdAt,
                          updated_at   AS updatedAt
                """;

        return jdbcClient.sql(sql)
                .param("id", id)
                .param("name", department.getName())
                .param("deleted", department.getDeleted())
                .query(CurriculumDepartment.class)
                .single();
    }

    public void softDelete(Long id) {
        String sql = """
                UPDATE curriculum_department
                SET is_deleted = TRUE,
                    updated_at = now()
                WHERE id = :id  
                """;

        jdbcClient.sql(sql)
                .param("id", id)
                .update();
    }
}