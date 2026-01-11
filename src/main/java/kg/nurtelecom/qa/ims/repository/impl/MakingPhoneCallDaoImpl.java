package kg.nurtelecom.qa.ims.repository.impl;

import kg.nurtelecom.qa.ims.mapper.MakingPhoneCallRowMapper;
import kg.nurtelecom.qa.ims.model.MakingPhoneCall;
import kg.nurtelecom.qa.ims.repository.MakingPhoneCallDao;
import kg.nurtelecom.qa.ims.util.SqlLoader;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public class MakingPhoneCallDaoImpl implements MakingPhoneCallDao {

    private final SqlLoader sqlLoader;
    private final JdbcClient jdbcClient;

    public MakingPhoneCallDaoImpl(SqlLoader sqlLoader, JdbcClient jdbcClient) {
        this.sqlLoader = sqlLoader;
        this.jdbcClient = jdbcClient;
    }

    @Override
    public List<MakingPhoneCall> findAll() {
        String sql = sqlLoader.load("sql/making_phone_call/find_all.sql");
        return jdbcClient
                .sql(sql)
                .query(new MakingPhoneCallRowMapper())
                .list();
    }


    @Override
    public Optional<MakingPhoneCall> findById(UUID id) {
        String sql = sqlLoader.load("sql/making_phone_call/find_by_id.sql");

        return jdbcClient
                .sql(sql)
                .param("id", id)
                .query(new MakingPhoneCallRowMapper())
                .optional();
    }

    @Override
    public MakingPhoneCall save(MakingPhoneCall mPC) {

        String sql = sqlLoader.load("sql/making_phone_call/save.sql");

        UUID generatedId = jdbcClient
                .sql(sql)
                .param("call_count", mPC.getCallCount())
                .param("note", mPC.getNote())
                .param("created_at", mPC.getCreatedAt())
                .param("updated_at", mPC.getUpdatedAt())
                .param("candidate_id", mPC.getCandidate().getId())
                .param("selection_test_id", mPC.getSelectionTest().getId())
                .param("call_status_id", mPC.getCallStatus().getId())
                .query(UUID.class)
                .single();
        mPC.setId(generatedId);
        return mPC;
    }

    @Override
    public MakingPhoneCall update(MakingPhoneCall mPC) {
        String sql = sqlLoader.load("sql/making_phone_call/update.sql");
        jdbcClient.sql(sql)
                .param("id", mPC.getId())
                .param("call_count", mPC.getCallCount())
                .param("note", mPC.getNote())
                .param("updated_at", mPC.getUpdatedAt())
                .param("candidate_id", mPC.getCandidate().getId())
                .param("selection_test_id", mPC.getSelectionTest().getId())
                .param("call_status_id", mPC.getCallStatus().getId())
                .update();
        return mPC;
    }


    @Override
    public void deleteAll() {
        String sql = sqlLoader.load("sql/making_phone_call/delete_all.sql");
        jdbcClient.sql(sql).update();
    }

    @Override
    public void deleteById(UUID id) {
        String sql = sqlLoader.load("sql/making_phone_call/delete_by_id.sql");
        jdbcClient.sql(sql)
                .param("id", id)
                .update();
    }
}
