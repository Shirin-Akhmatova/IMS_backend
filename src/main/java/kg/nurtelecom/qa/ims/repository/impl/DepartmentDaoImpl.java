package kg.nurtelecom.qa.ims.repository.impl;

import kg.nurtelecom.qa.ims.mapper.DepartmentRowMapper;
import kg.nurtelecom.qa.ims.model.Department;
import kg.nurtelecom.qa.ims.repository.DepartmentDao;
import kg.nurtelecom.qa.ims.util.SqlLoader;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public class DepartmentDaoImpl implements DepartmentDao {

    private static final Logger log = LoggerFactory.getLogger(DepartmentDaoImpl.class);
    private final JdbcClient jdbcClient;
    private final SqlLoader sqlLoader;

    public DepartmentDaoImpl(JdbcClient jdbcClient, SqlLoader sqlLoader){
        this.jdbcClient = jdbcClient;
        this.sqlLoader = sqlLoader;
    }

    @Override
    public List<Department> findAll() {
        log.trace("Executing findAll query");
        String sql = sqlLoader.load("sql/department/find_all.sql");
        List<Department> departments = jdbcClient.sql(sql)
                .query(new DepartmentRowMapper())
                .list();
        log.debug("Found {} departments in database", departments.size());
        return departments;
    }

    @Override
    public Optional<Department> findById(UUID id) {
        log.trace("Executing findById query for id: {}", id);
        String sql = sqlLoader.load("sql/department/find_by_id.sql");

        Optional<Department> department = jdbcClient.sql(sql)
                .param("id", id)
                .query(new DepartmentRowMapper())
                .optional();
        log.debug("Department with id {} {}", id, department.isPresent() ? "found" : "not found");
        return department;
    }


    @Override
    public Department save(Department department) {
        log.trace("Executing save query for department: {}", department.getDepartmentTitle());
        String sql = sqlLoader.load("sql/department/save.sql");

        LocalDateTime now = LocalDateTime.now();
        UUID id = UUID.randomUUID();

        jdbcClient.sql(sql)
                .param("id", id)
                .param("department_title", department.getDepartmentTitle())
                .param("is_deleted", false)
                .param("created_at", now)
                .param("updated_at", now)
                .update();

        department.setId(id);
        department.setCreatedAt(now);
        department.setUpdatedAt(now);
        department.setDeleted(false);

        log.debug("Department saved with id: {}", id);
        return department;
    }


    @Override
    public Department update(Department department) {
        log.trace("Updating department with id: {}", department.getId());
        String sql = sqlLoader.load("sql/department/update.sql");

        LocalDateTime now = LocalDateTime.now();

        int rowsAffected = jdbcClient.sql(sql)
                .param("department_title", department.getDepartmentTitle())
                .param("updated_at", now)
                .param("id", department.getId())
                .update();

        if (rowsAffected == 0) {
            log.error("Failed to update department: id={}, rows affected: 0", department.getId());
            throw new RuntimeException("Department not found or already deleted: " + department.getId());
        }

        department.setUpdatedAt(now);
        log.debug("Department updated successfully: id={}, rows affected: {}", department.getId(), rowsAffected);
        return department;
    }


    @Override
    public void deleteById(UUID id) {
        log.trace("Deleting department with id: {}", id);
        String sql = sqlLoader.load("sql/department/delete_by_id.sql");
        LocalDateTime now = LocalDateTime.now();

        int rowsAffected = jdbcClient.sql(sql)
                .param("updated_at", now)
                .param("id", id)
                .update();

        if (rowsAffected == 0) {
            log.error("Failed to delete department: id={}, rows affected: 0", id);
            throw new RuntimeException("Department not found or already deleted: " + id);
        }
        log.debug("Department soft deleted successfully: id={}, rows affected: {}", id, rowsAffected);
    }
}

