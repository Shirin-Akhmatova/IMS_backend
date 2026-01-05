package kg.nurtelecom.qa.ims.repository.impl;

import kg.nurtelecom.qa.ims.repository.TypeOfLessonDao;
import kg.nurtelecom.qa.ims.model.TypeOfLesson;
import kg.nurtelecom.qa.ims.util.SqlLoader;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public class TypeOfLessonDaoImpl implements TypeOfLessonDao {

    private final JdbcClient jdbcClient;
    private final SqlLoader sqlLoader;

    public TypeOfLessonDaoImpl(JdbcClient jdbcClient, SqlLoader sqlLoader) {
        this.jdbcClient = jdbcClient;
        this.sqlLoader = sqlLoader;
    }

    @Override
    public List<TypeOfLesson> findAll() {
        String sql = sqlLoader.load("sql/type_of_lesson/find_all.sql");
        return jdbcClient.sql(sql)
                .query(TypeOfLesson.class)
                .list();
    }

    @Override
    public Optional<TypeOfLesson> findById(UUID id) {
        String sql = sqlLoader.load("sql/type_of_lesson/find_by_id.sql");
        return jdbcClient.sql(sql)
                .param("id", id)
                .query(TypeOfLesson.class)
                .optional();
    }

    @Override
    public TypeOfLesson save(TypeOfLesson type) {
        String sql = sqlLoader.load("sql/type_of_lesson/save.sql");

        LocalDateTime now = LocalDateTime.now();
        UUID id = UUID.randomUUID();

        jdbcClient.sql(sql)
                .param("id", id)
                .param("lessonName", type.getLessonName())
                .param("isDeleted", false)
                .param("createdAt", now)
                .param("updatedAt", now)
                .update();

        type.setId(id);
        type.setCreatedAt(now);
        type.setUpdatedAt(now);
        type.setDeleted(false);

        return type;
    }

    @Override
    public TypeOfLesson update(UUID id, TypeOfLesson type) {
        String sql = sqlLoader.load("sql/type_of_lesson/update.sql");
        LocalDateTime now = LocalDateTime.now();

        int rowsAffected = jdbcClient.sql(sql)
                .param("lessonName", type.getLessonName())
                .param("updatedAt", now)
                .param("id", id)
                .update();

        if (rowsAffected == 0) {
            throw new RuntimeException("Type of lesson not found with id: " + id);
        }

        type.setId(id);
        type.setUpdatedAt(now);
        return type;
    }

    @Override
    public void delete(UUID id) {
        String sql = sqlLoader.load("sql/type_of_lesson/delete_by_id.sql");

        int rowsAffected = jdbcClient.sql(sql)
                .param("updatedAt", LocalDateTime.now())
                .param("id", id)
                .update();

        if (rowsAffected == 0) {
            throw new RuntimeException("Type of lesson not found with id: " + id);
        }
    }
}
