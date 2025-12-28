package kg.nurtelecom.qa.ims.repository.impl;

import kg.nurtelecom.qa.ims.model.CallStatus;
import kg.nurtelecom.qa.ims.repository.CallStatusDao;
import kg.nurtelecom.qa.ims.util.SqlLoader;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;

import java.util.List;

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
        String sql = sqlLoader.load("sql/call_Status/find_all.sql");
        return jdbcClient
                .sql(sql)
                .query(CallStatus.class)
                .list();
    }
}
