package kg.nurtelecom.qa.ims.repository;

import kg.nurtelecom.qa.ims.model.Lesson;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class LessonRepository {

    private final JdbcClient jdbcClient;

    public LessonRepository(JdbcClient jdbcClient) {
        this.jdbcClient = jdbcClient;
    }

    private static final String BASE_SELECT = """
            SELECT id,
                   name,
                   is_deleted   AS deleted,
                   created_at   AS createdAt,
                   updated_at   AS updatedAt
            FROM lesson
            """;

    public List<Lesson> findAll() {
        return jdbcClient.sql(BASE_SELECT)
                .query(Lesson.class)
                .list();
    }

    public Optional<Lesson> findById(Long id) {
        String sql = BASE_SELECT + " WHERE id = :id";
        return jdbcClient.sql(sql)
                .param("id", id)
                .query(Lesson.class)
                .optional();
    }

    public Lesson insert(Lesson lesson) {
        String sql = """
                INSERT INTO lesson (
                    name, is_deleted
                )
                VALUES (:name, COALESCE(:deleted, FALSE))
                RETURNING id,
                          name,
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

    public Lesson update(Long id, Lesson lesson) {
        String sql = """
                UPDATE lesson
                SET name       = :name,
                    is_deleted = COALESCE(:deleted, FALSE),
                    updated_at = now()
                WHERE id = :id
                RETURNING id,
                          name,
                          is_deleted   AS deleted,
                          created_at   AS createdAt,
                          updated_at   AS updatedAt
                """;

        return jdbcClient.sql(sql)
                .param("id", id)
                .param("name", lesson.getName())
                .param("deleted", lesson.getDeleted())
                .query(Lesson.class)
                .single();
    }

    public void softDelete(Long id) {
        String sql = """
                UPDATE lesson
                SET is_deleted = TRUE,
                    updated_at = now()
                WHERE id = :id  
                """;

        jdbcClient.sql(sql)
                .param("id", id)
                .update();
    }
}