package kg.nurtelecom.qa.ims.repository.impl;

import kg.nurtelecom.qa.ims.repository.TypeOfLessonDao;
import kg.nurtelecom.qa.ims.model.TypeOfLesson;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class TypeOfLessonDaoImpl implements TypeOfLessonDao {

    private final JdbcClient jdbcClient;

    public TypeOfLessonDaoImpl(JdbcClient jdbcClient) {
        this.jdbcClient = jdbcClient;
    }

    private static final String BASE_SELECT = """
            SELECT id,
                   lesson_name AS lessonName,
                   is_deleted  AS deleted,
                   created_at  AS createdAt,
                   updated_at  AS updatedAt
            FROM type_of_lessons
            WHERE is_deleted = FALSE
            """;

    @Override
    public List<TypeOfLesson> findAll() {
        return jdbcClient.sql(BASE_SELECT).query(TypeOfLesson.class).list();
    }

    @Override
    public Optional<TypeOfLesson> findById(Long id) {
        String sql = BASE_SELECT + " AND id = :id";
        return jdbcClient.sql(sql)
                .param("id", id)
                .query(TypeOfLesson.class)
                .optional();
    }

    @Override
    public TypeOfLesson save(TypeOfLesson type) {
        String sql = """
                INSERT INTO type_of_lessons (lesson_name, is_deleted)
                VALUES (:lessonName, COALESCE(:deleted, FALSE))
                RETURNING id,
                          lesson_name AS lessonName,
                          is_deleted  AS deleted,
                          created_at  AS createdAt,
                          updated_at  AS updatedAt
                """;

        return jdbcClient.sql(sql)
                .param("lessonName", type.getLessonName())
                .param("deleted", type.getDeleted())
                .query(TypeOfLesson.class)
                .single();
    }

    @Override
    public void update(Long id, TypeOfLesson type) {
        String sql = """
                UPDATE type_of_lessons
                SET lesson_name = :lessonName,
                    is_deleted = COALESCE(:deleted, FALSE),
                    updated_at = now()
                WHERE id = :id AND is_deleted = FALSE
                """;

        jdbcClient.sql(sql)
                .param("id", id)
                .param("lessonName", type.getLessonName())
                .param("deleted", type.getDeleted())
                .update();
    }

    @Override
    public void delete(Long id) {
        jdbcClient.sql("UPDATE type_of_lessons SET is_deleted = TRUE, updated_at = now() WHERE id = :id")
                .param("id", id)
                .update();
    }
}
