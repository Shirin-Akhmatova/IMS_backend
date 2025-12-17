package kg.nurtelecom.qa.ims.repository.impl;

import kg.nurtelecom.qa.ims.repository.TypeOfLessonDao;
import kg.nurtelecom.qa.ims.model.TypeOfLesson;
import kg.nurtelecom.qa.ims.util.SqlLoader;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;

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
        String sql = sqlLoader.load("sql.type_of_lesson/find_all.sql");
        return jdbcClient.sql(sql)
                .query(TypeOfLesson.class)
                .list();
    }

    @Override
    public Optional<TypeOfLesson> findById(UUID id) {  // UUID вместо Long
        String sql = sqlLoader.load("sql.type_of_lesson/find_by_id.sql");
        return jdbcClient.sql(sql)
                .param("id", id)
                .query(TypeOfLesson.class)
                .optional();
    }

    @Override
    public TypeOfLesson save(TypeOfLesson type) {
        String sql = sqlLoader.load("sql.type_of_lesson/save.sql");
        return jdbcClient.sql(sql)
                .param("lessonName", type.getLessonName())
                .query(TypeOfLesson.class)
                .single();
    }

    @Override
    public void update(UUID id, TypeOfLesson type) {  // UUID вместо Long
        String sql = sqlLoader.load("sql.type_of_lesson/update.sql");
        int updated = jdbcClient.sql(sql)
                .param("id", id)
                .param("lessonName", type.getLessonName())
                .param("isDeleted", type.getDeleted())
                .update();
        if (updated == 0) {
            throw new RuntimeException("Type of lesson not found with id: " + id);
        }
    }

    @Override
    public void delete(UUID id) {  // UUID вместо Long
        String sql = sqlLoader.load("sql.type_of_lesson/delete_by_id.sql");
        int deleted = jdbcClient.sql(sql)
                .param("id", id)
                .update();
        if (deleted == 0) {
            throw new RuntimeException("Type of lesson not found with id: " + id);
        }
    }
}
