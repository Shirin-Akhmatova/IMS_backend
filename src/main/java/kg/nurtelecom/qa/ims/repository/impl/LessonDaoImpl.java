package kg.nurtelecom.qa.ims.repository.impl;

import kg.nurtelecom.qa.ims.model.Lesson;
import kg.nurtelecom.qa.ims.repository.LessonDao;
import kg.nurtelecom.qa.ims.util.SqlLoader;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public class LessonDaoImpl implements LessonDao {

    private final JdbcClient jdbcClient;
    private final SqlLoader sqlLoader;

    public LessonDaoImpl(JdbcClient jdbcClient, SqlLoader sqlLoader) {
        this.jdbcClient = jdbcClient;
        this.sqlLoader = sqlLoader;
    }

    @Override
    public List<Lesson> findAll() {
        String sql = sqlLoader.load("sql/lesson/find_all.sql");
        return jdbcClient
                .sql(sql)
                .query(Lesson.class)
                .list();
    }

    @Override
    public Optional<Lesson> findById(UUID id) {
        String sql = sqlLoader.load("sql/lesson/find_by_id.sql");
        return jdbcClient
                .sql(sql)
                .param("id", id)
                .query(Lesson.class)
                .optional();
    }

    @Override
    public Lesson save(Lesson lesson) {
        String sql = sqlLoader.load("sql/lesson/save.sql");
        return jdbcClient
                .sql(sql)
                .param("name", lesson.getName())
                .param("deleted", lesson.getDeleted() != null ? lesson.getDeleted() : false)
                .query(Lesson.class)
                .single();
    }

    @Override
    public Lesson update(UUID id, Lesson lesson) {
        String sql = sqlLoader.load("sql/lesson/update.sql");
        return jdbcClient
                .sql(sql)
                .param("id", id)
                .param("name", lesson.getName())
                .query(Lesson.class)
                .single();
    }

    @Override
    public void deleteAll() {
        String sql = sqlLoader.load("sql/lesson/delete_all.sql");
        jdbcClient
                .sql(sql)
                .update();
    }

    @Override
    public void deleteById(UUID id) {
        String sql = sqlLoader.load("sql/lesson/delete_by_id.sql");
        jdbcClient
                .sql(sql)
                .param("id", id)
                .update();
    }
}