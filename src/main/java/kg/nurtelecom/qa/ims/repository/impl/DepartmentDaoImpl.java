package kg.nurtelecom.qa.ims.repository.impl;

import kg.nurtelecom.qa.ims.mapper.DepartmentRowMapper;
import kg.nurtelecom.qa.ims.model.Department;
import kg.nurtelecom.qa.ims.repository.DepartmentDao;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public class DepartmentDaoImpl implements DepartmentDao {

    private final JdbcClient jdbcClient;

    public DepartmentDaoImpl(JdbcClient jdbcClient){
        this.jdbcClient = jdbcClient;
    }


    @Override
    public Department save(Department department) {
        String sql = """
                INSERT INTO departments(department_title, is_deleted, created_at, updated_at)
                VALUES(:department_title, :is_deleted, :created_at, :updated_at)
      
                """;
        LocalDateTime now = LocalDateTime.now();
        KeyHolder keyHolder = new GeneratedKeyHolder();

        jdbcClient.sql(sql)
                .param("department_title", department.getDepartmentTitle())
                .param("is_deleted", false)
                .param("created_at", now)
                .param("updated_at", now)
                .update(keyHolder, new String[]{"id"});


        Long generatedId = keyHolder.getKeyAs(Long.class);
        department.setId(generatedId);
        department.setCreatedAt(now);
        department.setUpdatedAt(now);
        department.setDeleted(false);

        return department;
    }

    @Override
    public Optional<Department> findById(Long id) {
        String sql = """
                 SELECT * FROM departments
                 WHERE id = :id AND is_deleted = false
                """;
        return jdbcClient.sql(sql)
                .param("id", id)
                .query(new DepartmentRowMapper())
                .optional();
    }

    @Override
    public List<Department> findAll() {
        String sql = """
                SELECT * FROM departments
                WHERE is_deleted = false
                ORDER BY department_title
                """;

        return jdbcClient.sql(sql)
                .query(new DepartmentRowMapper())
                .list();
    }

    @Override
    public Department update(Department department) {
        String sql = """
                UPDATE departments
                SET department_title = :department_title, updated_at = :updated_at
                WHERE id = :id AND is_deleted = false
                """;

        LocalDateTime now = LocalDateTime.now();

        int rowsAffected = jdbcClient.sql(sql)
                .param("department_title", department.getDepartmentTitle())
                .param("updated_at", now)
                .param("id", department.getId())
                .update();

        if (rowsAffected == 0) {
            throw new RuntimeException("Department not found or already deleted: " + department.getId());
        }

        department.setUpdatedAt(now);
        return department;
    }

    @Override
    public void deleteById(Long id) {
        String sql = """
                UPDATE departments
                SET is_deleted = true, updated_at = :updated_at
                WHERE id = :id AND is_deleted = false
                """;
        LocalDateTime now = LocalDateTime.now();

        int rowsAffected = jdbcClient.sql(sql)
                .param("updated_at", now)
                .param("id", id)
                .update();

        if (rowsAffected == 0) {
            throw new RuntimeException("Department not found or already deleted: " + id);
        }
    }
}

