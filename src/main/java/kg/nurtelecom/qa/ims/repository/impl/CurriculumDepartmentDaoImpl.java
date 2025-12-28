package kg.nurtelecom.qa.ims.repository.impl;

import kg.nurtelecom.qa.ims.model.CurriculumDepartment;
import kg.nurtelecom.qa.ims.repository.CurriculumDepartmentDao;
import kg.nurtelecom.qa.ims.util.SqlLoader;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public class CurriculumDepartmentDaoImpl implements CurriculumDepartmentDao {

    private final JdbcClient jdbcClient;
    private final SqlLoader sqlLoader;

    public CurriculumDepartmentDaoImpl(JdbcClient jdbcClient, SqlLoader sqlLoader) {
        this.jdbcClient = jdbcClient;
        this.sqlLoader = sqlLoader;
    }

    @Override
    public List<CurriculumDepartment> findAll() {
        String sql = sqlLoader.load("sql/curriculum_department/find_all.sql");
        return jdbcClient.sql(sql)
                .query(CurriculumDepartment.class)
                .list();
    }

    @Override
    public Optional<CurriculumDepartment> findById(UUID id) {
        String sql = sqlLoader.load("sql/curriculum_department/find_by_id.sql");
        return jdbcClient.sql(sql)
                .param("id", id)
                .query(CurriculumDepartment.class)
                .optional();
    }

    @Override
    public CurriculumDepartment save(CurriculumDepartment department) {
        String sql = sqlLoader.load("sql/curriculum_department/save.sql");

        LocalDateTime now = LocalDateTime.now();
        UUID id = UUID.randomUUID();

        jdbcClient.sql(sql)
                .param("id", id)
                .param("cdName", department.getCdName())
                .param("isDeleted", false)
                .param("createdAt", now)
                .param("updatedAt", now)
                .update();

        department.setId(id);
        department.setCreatedAt(now);
        department.setUpdatedAt(now);
        department.setDeleted(false);

        return department;
    }

    @Override
    public CurriculumDepartment update(UUID id, CurriculumDepartment department) {
        String sql = sqlLoader.load("sql/curriculum_department/update.sql");
        LocalDateTime now = LocalDateTime.now();

        int rowsAffected = jdbcClient.sql(sql)
                .param("cdName", department.getCdName())
                .param("updatedAt", now)
                .param("id", id)
                .update();

        if (rowsAffected == 0) {
            throw new RuntimeException("Curriculum department not found with id: " + id);
        }

        department.setId(id);
        department.setUpdatedAt(now);
        return department;
    }

    @Override
    public void delete(UUID id) {
        String sql = sqlLoader.load("sql/curriculum_department/delete_by_id.sql");

        int rowsAffected = jdbcClient.sql(sql)
                .param("updatedAt", LocalDateTime.now())
                .param("id", id)
                .update();

        if (rowsAffected == 0) {
            throw new RuntimeException("Curriculum department not found with id: " + id);
        }
    }

    @Override
    public void deleteAll() {
        String sql = sqlLoader.load("sql/curriculum_department/delete_all.sql");
        jdbcClient.sql(sql).update();
    }
}
