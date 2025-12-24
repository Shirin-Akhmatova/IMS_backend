package kg.nurtelecom.qa.ims.repository.impl;

import kg.nurtelecom.qa.ims.model.SelectionTest;
import kg.nurtelecom.qa.ims.repository.SelectionTestDao;
import kg.nurtelecom.qa.ims.util.SqlLoader;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.sql.Timestamp;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public class SelectionTestDaoImpl implements SelectionTestDao {

    private final JdbcTemplate jdbcTemplate;
    private final SqlLoader sqlLoader;

    public SelectionTestDaoImpl(JdbcTemplate jdbcTemplate, SqlLoader sqlLoader) {
        this.jdbcTemplate = jdbcTemplate;
        this.sqlLoader = sqlLoader;
    }

    private final RowMapper<SelectionTest> rowMapper = (rs, rowNum) -> {
        SelectionTest st = new SelectionTest();

        st.setId(rs.getObject("id", UUID.class));

        Timestamp startTs = rs.getTimestamp("start_test");
        st.setStartTest(startTs != null ? startTs.toLocalDateTime() : null);

        Timestamp endTs = rs.getTimestamp("end_test");
        st.setEndTest(endTs != null ? endTs.toLocalDateTime() : null);

        st.setDurationTest(rs.getString("duration_test"));

        BigDecimal scores = rs.getBigDecimal("scores");
        st.setScores(scores != null ? scores : BigDecimal.ZERO);

        st.setPassedTest(rs.getObject("passed_test", Boolean.class));
        st.setDeleted(rs.getObject("is_deleted", Boolean.class));

        Timestamp createdTs = rs.getTimestamp("created_at");
        st.setCreatedAt(createdTs != null ? createdTs.toLocalDateTime() : null);

        Timestamp updatedTs = rs.getTimestamp("updated_at");
        st.setUpdatedAt(updatedTs != null ? updatedTs.toLocalDateTime() : null);

        st.setCandidateId(rs.getObject("candidate_id", UUID.class));

        return st;
    };


    @Override
    public List<SelectionTest> findAll() {
        String sql = sqlLoader.load("sql/selection_test/find_all.sql");
        return jdbcTemplate.query(sql, rowMapper);
    }

    @Override
    public Optional<SelectionTest> findById(UUID id) {
        String sql = sqlLoader.load("sql/selection_test/find_by_id.sql");
        return jdbcTemplate.query(sql, rowMapper, id).stream().findFirst();
    }

    @Override
    public SelectionTest insert(SelectionTest selectionTest) {
        String sql = sqlLoader.load("sql/selection_test/insert.sql");
        return jdbcTemplate.queryForObject(
                sql,
                rowMapper,
                selectionTest.getStartTest() != null ? Timestamp.valueOf(selectionTest.getStartTest()) : null,
                selectionTest.getEndTest() != null ? Timestamp.valueOf(selectionTest.getEndTest()) : null,
                selectionTest.getDurationTest(), // в SQL будет ?::interval
                selectionTest.getScores(),
                selectionTest.getPassedTest() != null ? selectionTest.getPassedTest() : false,
                selectionTest.getDeleted() != null ? selectionTest.getDeleted() : false,
                selectionTest.getCandidateId()
        );
    }

    @Override
    public SelectionTest update(UUID id, SelectionTest selectionTest) {
        String sql = sqlLoader.load("sql/selection_test/update.sql");
        return jdbcTemplate.queryForObject(
                sql,
                rowMapper,
                selectionTest.getStartTest() != null ? Timestamp.valueOf(selectionTest.getStartTest()) : null,
                selectionTest.getEndTest() != null ? Timestamp.valueOf(selectionTest.getEndTest()) : null,
                selectionTest.getDurationTest(),
                selectionTest.getScores(),
                selectionTest.getPassedTest() != null ? selectionTest.getPassedTest() : false,
                selectionTest.getDeleted() != null ? selectionTest.getDeleted() : false,
                selectionTest.getCandidateId(),
                id
        );
    }

    @Override
    public void delete(UUID id) {
        String sql = sqlLoader.load("sql/selection_test/delete.sql");
        jdbcTemplate.update(sql, id);
    }
}
