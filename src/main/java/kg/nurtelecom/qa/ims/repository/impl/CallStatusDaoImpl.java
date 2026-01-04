package kg.nurtelecom.qa.ims.repository.impl;

import kg.nurtelecom.qa.ims.model.CallStatus;
import kg.nurtelecom.qa.ims.repository.CallStatusDao;
import kg.nurtelecom.qa.ims.util.SqlLoader;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public class CallStatusDaoImpl implements CallStatusDao {

    private final JdbcClient jdbcClient;
    private final SqlLoader sqlLoader;

    public CallStatusDaoImpl(JdbcClient jdbcClient, SqlLoader sqlLoader) {
        this.jdbcClient = jdbcClient;
        this.sqlLoader = sqlLoader;
    }

    @Override
    public List<CallStatus> findAll() {
        String sql = sqlLoader.load("sql/call_status/find_all.sql");
        return jdbcClient
                .sql(sql)
                .query(CallStatus.class)
                .list();
    }

    @Override
    public Optional<CallStatus> findById(UUID id) {
        String sql = sqlLoader.load("sql/call_status/find_by_id.sql");
        return jdbcClient
                .sql(sql)
                .param("id", id)
                .query(CallStatus.class)
                .optional();
    }

    @Override
    public CallStatus save(CallStatus callStatus) {
        String sql = sqlLoader.load("sql/call_status/save.sql");
        jdbcClient
                .sql(sql)
                .param("id", callStatus.getId())
                .param("name", callStatus.getName())
                .param("isDeleted", callStatus.isDeleted())
                .param("createdAt", callStatus.getCreatedAt())
                .param("updatedAt", callStatus.getUpdatedAt())
                .update();

        return callStatus;
    }


    @Override
    public CallStatus update(CallStatus callStatus) {
        String sql = sqlLoader.load("sql/call_status/update.sql");
        jdbcClient
                .sql(sql)
                .param("id", callStatus.getId())
                .param("name", callStatus.getName())
                .param("isDeleted", callStatus.isDeleted())
                .param("updatedAt", callStatus.getUpdatedAt())
                .update();
        return callStatus;
    }

    @Override
    public void deleteAll() {
        String sql = sqlLoader.load("sql/call_status/delete_all.sql");
        jdbcClient
                .sql(sql)
                .update();
    }

    @Override
    public void deleteById(UUID id) {
        String sql = sqlLoader.load("sql/call_status/delete_by_id.sql");
        jdbcClient
                .sql(sql)
                .param("id", id)
                .update();
    }
}
