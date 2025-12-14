package kg.nurtelecom.qa.ims.repository.impl;

import kg.nurtelecom.qa.ims.model.Topic;
import kg.nurtelecom.qa.ims.repository.TopicDao;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class TopicDaoImpl implements TopicDao {

    private final JdbcClient jdbcClient;

    public TopicDaoImpl(JdbcClient jdbcClient) {
        this.jdbcClient = jdbcClient;
    }

    private static final String BASE_SELECT = """
            SELECT id,
                   topic_name   AS name,
                   is_deleted   AS deleted,
                   created_at   AS createdAt,
                   updated_at   AS updatedAt
            FROM topics
            WHERE is_deleted = FALSE
            """;

    @Override
    public List<Topic> findAll() {
        return jdbcClient.sql(BASE_SELECT)
                .query(Topic.class)
                .list();
    }

    @Override
    public Optional<Topic> findById(Long id) {
        String sql = BASE_SELECT + " AND id = :id";
        return jdbcClient.sql(sql)
                .param("id", id)
                .query(Topic.class)
                .optional();
    }

    @Override
    public Topic save(Topic topic) {
        String sql = """
                INSERT INTO topics (topic_name, is_deleted, created_at, updated_at)
                VALUES (:name, COALESCE(:deleted, FALSE), now(), now())
                RETURNING id,
                          topic_name   AS name,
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

    @Override
    public Topic update(Long id, Topic topic) {
        String sql = """
                UPDATE topics
                SET topic_name  = :name,
                    updated_at  = now()
                WHERE id = :id
                RETURNING id,
                          topic_name   AS name,
                          is_deleted   AS deleted,
                          created_at   AS createdAt,
                          updated_at   AS updatedAt
                """;

        return jdbcClient.sql(sql)
                .param("id", id)
                .param("name", topic.getName())
                .query(Topic.class)
                .single();
    }

    @Override
    public void delete(Long id) {
        String sql = """
                UPDATE topics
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
                UPDATE topics
                SET is_deleted = TRUE,
                    updated_at = now()
                WHERE is_deleted = FALSE
                """;

        jdbcClient.sql(sql)
                .update();
    }
}