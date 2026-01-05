package kg.nurtelecom.qa.ims.repository.impl;

import kg.nurtelecom.qa.ims.model.Curriculum;
import kg.nurtelecom.qa.ims.repository.CurriculumDao;
import kg.nurtelecom.qa.ims.util.SqlLoader;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public class CurriculumDaoImpl implements CurriculumDao {

    private final JdbcClient jdbcClient;
    private final SqlLoader sqlLoader;

    public CurriculumDaoImpl(JdbcClient jdbcClient, SqlLoader sqlLoader) {
        this.jdbcClient = jdbcClient;
        this.sqlLoader = sqlLoader;
    }

    @Override
    public List<Curriculum> findAll() {
        String sql = sqlLoader.load("sql/curriculum/find_all.sql");
        return jdbcClient.sql(sql)
                .query(Curriculum.class)
                .list();
    }

    @Override
    public Optional<Curriculum> findById(UUID id) {
        String sql = sqlLoader.load("sql/curriculum/find_by_id.sql");
        return jdbcClient.sql(sql)
                .param("id", id)
                .query(Curriculum.class)
                .optional();
    }

    @Override
    public Curriculum save(Curriculum curriculum) {
        String sql = sqlLoader.load("sql/curriculum/save.sql");

        LocalDateTime now = LocalDateTime.now();
        UUID id = UUID.randomUUID();

        jdbcClient.sql(sql)
                .param("id", id)
                .param("date", curriculum.getDate())
                .param("note", curriculum.getNote())
                .param("typeOfLessonId", curriculum.getTypeOfLessonId())
                .param("dayOfTheWeekId", curriculum.getDayOfTheWeekId())
                .param("departmentId", curriculum.getDepartmentId())
                .param("lessonsTopicId", curriculum.getLessonsTopicId())
                .param("teacherId", curriculum.getTeacherId())
                .param("isDeleted", false)
                .param("createdAt", now)
                .param("updatedAt", now)
                .update();

        curriculum.setId(id);
        curriculum.setCreatedAt(now);
        curriculum.setUpdatedAt(now);
        curriculum.setDeleted(false);

        return curriculum;
    }

    @Override
    public Curriculum update(UUID id, Curriculum curriculum) {
        String sql = sqlLoader.load("sql/curriculum/update.sql");
        LocalDateTime now = LocalDateTime.now();

        int rowsAffected = jdbcClient.sql(sql)
                .param("date", curriculum.getDate())
                .param("note", curriculum.getNote())
                .param("typeOfLessonId", curriculum.getTypeOfLessonId())
                .param("dayOfTheWeekId", curriculum.getDayOfTheWeekId())
                .param("departmentId", curriculum.getDepartmentId())
                .param("lessonsTopicId", curriculum.getLessonsTopicId())
                .param("teacherId", curriculum.getTeacherId())
                .param("updatedAt", now)
                .param("id", id)
                .update();

        if (rowsAffected == 0) {
            throw new RuntimeException("Curriculum not found with id: " + id);
        }

        curriculum.setId(id);
        curriculum.setUpdatedAt(now);
        return curriculum;
    }

    @Override
    public void delete(UUID id) {
        String sql = sqlLoader.load("sql/curriculum/delete_by_id.sql");

        int rowsAffected = jdbcClient.sql(sql)
                .param("updatedAt", LocalDateTime.now())
                .param("id", id)
                .update();

        if (rowsAffected == 0) {
            throw new RuntimeException("Curriculum not found with id: " + id);
        }
    }

    @Override
    public List<Curriculum> findByDepartmentId(UUID departmentId) {
        String baseSql = sqlLoader.load("sql/curriculum/find_all.sql");
        String sql = baseSql + " AND department_id = :departmentId ORDER BY date ASC";

        return jdbcClient.sql(sql)
                .param("departmentId", departmentId)
                .query(Curriculum.class)
                .list();
    }
}
