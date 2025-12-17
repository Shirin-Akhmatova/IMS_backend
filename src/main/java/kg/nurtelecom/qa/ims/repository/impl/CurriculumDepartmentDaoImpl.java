package kg.nurtelecom.qa.ims.repository.impl;

import kg.nurtelecom.qa.ims.model.CurriculumDepartment;
import kg.nurtelecom.qa.ims.repository.CurriculumDepartmentDao;
import kg.nurtelecom.qa.ims.util.SqlLoader;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;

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
        String sql = sqlLoader.load("sql.curriculum_department/find_all.sql");
        return jdbcClient.sql(sql)
                .query(CurriculumDepartment.class)
                .list();
    }

    @Override
    public Optional<CurriculumDepartment> findById(UUID id) {  // UUID вместо Long
        String sql = sqlLoader.load("sql.curriculum_department/find_by_id.sql");
        return jdbcClient.sql(sql)
                .param("id", id)
                .query(CurriculumDepartment.class)
                .optional();
    }

    @Override
    public CurriculumDepartment save(CurriculumDepartment department) {
        String sql = sqlLoader.load("sql.curriculum_department/save.sql");
        return jdbcClient.sql(sql)
                .param("cdName", department.getCdName())
                .query(CurriculumDepartment.class)
                .single();
    }

    @Override
    public void update(UUID id, CurriculumDepartment department) {  // UUID вместо Long
        String sql = sqlLoader.load("sql.curriculum_department/update.sql");
        int updated = jdbcClient.sql(sql)
                .param("id", id)
                .param("cdName", department.getCdName())
                .param("isDeleted", department.getDeleted())
                .update();
        if (updated == 0) {
            throw new RuntimeException("Curriculum department not found with id: " + id);
        }
    }

    @Override
    public void delete(UUID id) {  // UUID вместо Long
        String sql = sqlLoader.load("sql.curriculum_department/delete_by_id.sql");
        int deleted = jdbcClient.sql(sql)
                .param("id", id)
                .update();
        if (deleted == 0) {
            throw new RuntimeException("Curriculum department not found with id: " + id);
        }
    }

    @Override
    public void deleteAll() {
        String sql = sqlLoader.load("sql.curriculum_department/delete_all.sql");
        jdbcClient.sql(sql).update();
    }
}
