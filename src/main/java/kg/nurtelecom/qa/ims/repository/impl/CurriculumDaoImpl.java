package kg.nurtelecom.qa.ims.repository.impl;

import kg.nurtelecom.qa.ims.model.Curriculum;
import kg.nurtelecom.qa.ims.repository.CurriculumDao;
import kg.nurtelecom.qa.ims.util.SqlLoader;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;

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
        String sql = sqlLoader.load("sql.curriculum/find_all.sql");
        return jdbcClient.sql(sql)
                .query(Curriculum.class)
                .list();
    }

    @Override
    public Optional<Curriculum> findById(UUID id) {  // UUID вместо Long
        String sql = sqlLoader.load("sql.curriculum/find_by_id.sql");
        return jdbcClient.sql(sql)
                .param("id", id)
                .query(Curriculum.class)
                .optional();
    }

    @Override
    public Curriculum save(Curriculum curriculum) {
        String sql = sqlLoader.load("sql.curriculum/save.sql");
        return jdbcClient.sql(sql)
                .param("date", curriculum.getDate())
                .param("note", curriculum.getNote())
                .param("typeOfLessonId", curriculum.getTypeOfLessonId())
                .param("dayOfTheWeekId", curriculum.getDayOfTheWeekId())
                .param("departmentId", curriculum.getDepartmentId())
                .param("lessonsTopicId", curriculum.getLessonsTopicId())
                .param("teacherId", curriculum.getTeacherId())
                .query(Curriculum.class)
                .single();
    }

    @Override
    public void update(UUID id, Curriculum curriculum) {  // UUID вместо Long
        String sql = sqlLoader.load("sql.curriculum/update.sql");
        int updated = jdbcClient.sql(sql)
                .param("id", id)
                .param("date", curriculum.getDate())
                .param("note", curriculum.getNote())
                .param("typeOfLessonId", curriculum.getTypeOfLessonId())
                .param("dayOfTheWeekId", curriculum.getDayOfTheWeekId())
                .param("departmentId", curriculum.getDepartmentId())
                .param("lessonsTopicId", curriculum.getLessonsTopicId())
                .param("teacherId", curriculum.getTeacherId())
                .param("isDeleted", curriculum.getDeleted())
                .update();
        if (updated == 0) {
            throw new RuntimeException("Curriculum not found with id: " + id);
        }
    }

    @Override
    public void delete(UUID id) {  // UUID вместо Long
        String sql = sqlLoader.load("sql.curriculum/delete_by_id.sql");
        int deleted = jdbcClient.sql(sql)
                .param("id", id)
                .update();
        if (deleted == 0) {
            throw new RuntimeException("Curriculum not found with id: " + id);
        }
    }

    @Override
    public List<Curriculum> findByDepartmentId(UUID departmentId) {  // UUID вместо Long
        String baseSql = sqlLoader.load("sql.curriculum/find_all.sql");
        String sql = baseSql + " AND department_id = :departmentId ORDER BY date ASC";

        return jdbcClient.sql(sql)
                .param("departmentId", departmentId)
                .query(Curriculum.class)
                .list();
    }
}
