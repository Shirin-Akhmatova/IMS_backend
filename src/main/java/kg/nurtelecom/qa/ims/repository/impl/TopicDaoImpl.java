package kg.nurtelecom.qa.ims.repository.impl;

import kg.nurtelecom.qa.ims.model.Topic;
import kg.nurtelecom.qa.ims.repository.TopicDao;
import kg.nurtelecom.qa.ims.util.SqlLoader;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public class TopicDaoImpl implements TopicDao {

    private final JdbcClient jdbcClient;
    private final SqlLoader sqlLoader;

    public TopicDaoImpl(JdbcClient jdbcClient, SqlLoader sqlLoader) {
        this.jdbcClient = jdbcClient;
        this.sqlLoader = sqlLoader;
    }

    @Override
    public List<Topic> findAll() {
        String sql = sqlLoader.load("sql/topic/find_all.sql");
        return jdbcClient
                .sql(sql)
                .query(Topic.class)
                .list();
    }

    @Override
    public Optional<Topic> findById(UUID id) {
        String sql = sqlLoader.load("sql/topic/find_by_id.sql");
        return jdbcClient
                .sql(sql)
                .param("id", id)
                .query(Topic.class)
                .optional();
    }

    @Override
    public Topic save(Topic topic) {
        String sql = sqlLoader.load("sql/topic/save.sql");
        return jdbcClient
                .sql(sql)
                .param("name", topic.getName())
                .param("deleted", topic.getDeleted() != null ? topic.getDeleted() : false)
                .query(Topic.class)
                .single();
    }

    @Override
    public Topic update(UUID id, Topic topic) {
        String sql = sqlLoader.load("sql/topic/update.sql");
        return jdbcClient
                .sql(sql)
                .param("id", id)
                .param("name", topic.getName())
                .query(Topic.class)
                .single();
    }

    @Override
    public void deleteAll() {
        String sql = sqlLoader.load("sql/topic/delete_all.sql");
        jdbcClient
                .sql(sql)
                .update();
    }

    @Override
    public void deleteById(UUID id) {
        String sql = sqlLoader.load("sql/topic/delete_by_id.sql");
        jdbcClient
                .sql(sql)
                .param("id", id)
                .update();
    }
}
