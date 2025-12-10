package kg.nurtelecom.qa.ims.repository;

import kg.nurtelecom.qa.ims.model.TypeOfLesson;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class TypeOfLessonRepository {

    private final JdbcClient jdbcClient;

    public TypeOfLessonRepository(JdbcClient jdbcClient) {
        this.jdbcClient = jdbcClient;
    }

    private static final String BASE_SELECT = """
            SELECT id,
                   lesson_name AS lessonName,
                   is_deleted AS deleted,
                   created_at AS createdAt,
                   updated_at AS updatedAt
            FROM type_of_lessons
            """;

    public List<TypeOfLesson> findAll() {
        return jdbcClient.sql(BASE_SELECT)
                .query(TypeOfLesson.class)
                .list();
    }

    public Optional<TypeOfLesson> findById(Long id) {
        String sql = BASE_SELECT + " WHERE id = :id";
        return jdbcClient.sql(sql)
                .param("id", id)
                .query(TypeOfLesson.class)
                .optional();
    }

    public TypeOfLesson insert(TypeOfLesson type) {
        String sql = """
                INSERT INTO type_of_lessons (lesson_name, is_deleted)
                VALUES (:lessonName, COALESCE(:deleted, FALSE))
                RETURNING id,
                          lesson_name AS lessonName,
                          is_deleted AS deleted,
                          created_at AS createdAt,
                          updated_at AS updatedAt
                """;
        return jdbcClient.sql(sql)
                .param("lessonName", type.getLessonName())
                .param("deleted", type.getDeleted())
                .query(TypeOfLesson.class)
                .single();
    }

    public TypeOfLesson update(Long id, TypeOfLesson type) {
        String sql = """
                UPDATE type_of_lessons
                SET lesson_name = :lessonName,
                    is_deleted = COALESCE(:deleted, FALSE),
                    updated_at = now()
                WHERE id = :id
                RETURNING id,
                          lesson_name AS lessonName,
                          is_deleted AS deleted,
                          created_at AS createdAt,
                          updated_at AS updatedAt
                """;

        return jdbcClient.sql(sql)
                .param("id", id)
                .param("lessonName", type.getLessonName())
                .param("deleted", type.getDeleted())
                .query(TypeOfLesson.class)
                .single();
    }

    public void softDelete(Long id) {
        String sql = """
                UPDATE type_of_lessons
                SET is_deleted = TRUE,
                    updated_at = now()
                WHERE id = :id
                """;

        jdbcClient.sql(sql)
                .param("id", id)
                .update();
    }
}