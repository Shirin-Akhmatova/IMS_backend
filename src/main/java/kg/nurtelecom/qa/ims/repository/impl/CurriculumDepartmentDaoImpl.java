package kg.nurtelecom.qa.ims.repository.impl;

import kg.nurtelecom.qa.ims.model.CurriculumDepartment;
import kg.nurtelecom.qa.ims.repository.CurriculumDepartmentDao;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class CurriculumDepartmentDaoImpl implements CurriculumDepartmentDao {

    private final JdbcClient jdbcClient;

    public CurriculumDepartmentDaoImpl(JdbcClient jdbcClient) {
        this.jdbcClient = jdbcClient;
    }

    private static final String BASE_SELECT = """
            SELECT id,
                   cd_name      AS cdName,
                   is_deleted   AS deleted,
                   created_at   AS createdAt,
                   updated_at   AS updatedAt
            FROM curriculum_department
            WHERE is_deleted = FALSE
            """;

    @Override
    public List<CurriculumDepartment> findAll() {
        return jdbcClient.sql(BASE_SELECT)
                .query(CurriculumDepartment.class)
                .list();
    }

    @Override
    public Optional<CurriculumDepartment> findById(Long id) {
        String sql = BASE_SELECT + " AND id = :id";
        return jdbcClient.sql(sql)
                .param("id", id)
                .query(CurriculumDepartment.class)
                .optional();
    }

    @Override
    public CurriculumDepartment save(CurriculumDepartment curriculumDepartment) {
        String sql = """
                INSERT INTO curriculum_department (cd_name, is_deleted, created_at, updated_at)
                VALUES (:cdName, COALESCE(:deleted, FALSE), now(), now())
                RETURNING id,
                          cd_name      AS cdName,
                          is_deleted   AS deleted,
                          created_at   AS createdAt,
                          updated_at   AS updatedAt
                """;

        return jdbcClient.sql(sql)
                .param("cdName", curriculumDepartment.getCdName())
                .param("deleted", curriculumDepartment.getDeleted())
                .query(CurriculumDepartment.class)
                .single();
    }

    @Override
    public CurriculumDepartment update(Long id, CurriculumDepartment curriculumDepartment) {
        String sql = """
                UPDATE curriculum_department
                SET cd_name     = :cdName,
                    updated_at  = now()
                WHERE id = :id
                RETURNING id,
                          cd_name      AS cdName,
                          is_deleted   AS deleted,
                          created_at   AS createdAt,
                          updated_at   AS updatedAt
                """;

        return jdbcClient.sql(sql)
                .param("id", id)
                .param("cdName", curriculumDepartment.getCdName())
                .query(CurriculumDepartment.class)
                .single();
    }

    @Override
    public void delete(Long id) {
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

    @Override
    public void deleteAll() {
        String sql = """
                UPDATE curriculum_department
                SET is_deleted = TRUE,
                    updated_at = now()
                WHERE is_deleted = FALSE
                """;

        jdbcClient.sql(sql)
                .update();
    }
}