package kg.nurtelecom.qa.ims.repository.impl;

import kg.nurtelecom.qa.ims.model.Lesson;
import kg.nurtelecom.qa.ims.repository.LessonRepository;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class LessonRepositoryImpl implements LessonRepository {

    private final JdbcClient jdbcClient;

    public LessonRepositoryImpl(JdbcClient jdbcClient) {
        this.jdbcClient = jdbcClient;
    }

    private static final String BASE_SELECT = """
            SELECT id,
                   lesson_name  AS name,
                   is_deleted   AS deleted,
                   created_at   AS createdAt,
                   updated_at   AS updatedAt
            FROM lessons
            WHERE is_deleted = FALSE
            """;

    @Override
    public List<Lesson> findAll() {
        return jdbcClient.sql(BASE_SELECT)
                .query(Lesson.class)
                .list();
    }

    @Override
    public Optional<Lesson> findById(Long id) {
        String sql = BASE_SELECT + " AND id = :id";
        return jdbcClient.sql(sql)
                .param("id", id)
                .query(Lesson.class)
                .optional();
    }

    @Override
    public Lesson save(Lesson lesson) {
        String sql = """
                INSERT INTO lessons (lesson_name, is_deleted, created_at, updated_at)
                VALUES (:name, COALESCE(:deleted, FALSE), now(), now())
                RETURNING id,
                          lesson_name  AS name,
                          is_deleted   AS deleted,
                          created_at   AS createdAt,
                          updated_at   AS updatedAt
                """;

        return jdbcClient.sql(sql)
                .param("name", lesson.getName())
                .param("deleted", lesson.getDeleted())
                .query(Lesson.class)
                .single();
    }

    @Override
    public Lesson update(Long id, Lesson lesson) {
        String sql = """
                UPDATE lessons
                SET lesson_name = :name,
                    updated_at  = now()
                WHERE id = :id
                RETURNING id,
                          lesson_name  AS name,
                          is_deleted   AS deleted,
                          created_at   AS createdAt,
                          updated_at   AS updatedAt
                """;

        return jdbcClient.sql(sql)
                .param("id", id)
                .param("name", lesson.getName())
                .query(Lesson.class)
                .single();
    }

    @Override
    public void delete(Long id) {
        String sql = """
                UPDATE lessons
                SET is_deleted = TRUE,
                    updated_at = now()
                WHERE id = :id
                """;

        jdbcClient.sql(sql)
                .param("id", id)
                .update();
    }

    @Override
    public void deleteAll() {
        String sql = """
                UPDATE lessons
                SET is_deleted = TRUE,
                    updated_at = now()
                WHERE is_deleted = FALSE
                """;

        jdbcClient.sql(sql)
                .update();
    }
}