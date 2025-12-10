package kg.nurtelecom.qa.ims.repository;

import kg.nurtelecom.qa.ims.model.Topic;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class TopicRepository {

    private final JdbcClient jdbcClient;

    public TopicRepository(JdbcClient jdbcClient) {
        this.jdbcClient = jdbcClient;
    }

    private static final String BASE_SELECT = """
            SELECT id,
                   name,
                   is_deleted   AS deleted,
                   created_at   AS createdAt,
                   updated_at   AS updatedAt
            FROM topic
            """;

    public List<Topic> findAll() {
        return jdbcClient.sql(BASE_SELECT)
                .query(Topic.class)
                .list();
    }

    public Optional<Topic> findById(Long id) {
        String sql = BASE_SELECT + " WHERE id = :id";
        return jdbcClient.sql(sql)
                .param("id", id)
                .query(Topic.class)
                .optional();
    }

    public Topic insert(Topic topic) {
        String sql = """
                INSERT INTO topic (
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
                .param("name", topic.getName())
                .param("deleted", topic.getDeleted())
                .query(Topic.class)
                .single();
    }

    public Topic update(Long id, Topic topic) {
        String sql = """
                UPDATE topic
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
                .param("name", topic.getName())
                .param("deleted", topic.getDeleted())
                .query(Topic.class)
                .single();
    }

    public void softDelete(Long id) {
        String sql = """
                UPDATE topic
                SET is_deleted = TRUE,
                    updated_at = now()
                WHERE id = :id  
                """;

        jdbcClient.sql(sql)
                .param("id", id)
                .update();
    }
}