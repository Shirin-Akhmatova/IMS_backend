package kg.nurtelecom.qa.ims.mapper;

import kg.nurtelecom.qa.ims.model.SelectionTest;
import org.springframework.jdbc.core.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.UUID;

public class SelectionTestRowMapper implements RowMapper<SelectionTest> {

    @Override
    public SelectionTest mapRow(ResultSet rs, int rowNum) throws SQLException {
        SelectionTest st = new SelectionTest();

        st.setId(rs.getObject("id", UUID.class));

        Timestamp start = rs.getTimestamp("start_test");
        st.setStartTest(start != null ? start.toLocalDateTime() : null);

        Timestamp end = rs.getTimestamp("end_test");
        st.setEndTest(end != null ? end.toLocalDateTime() : null);

        // duration_test в БД interval, в модели String
        st.setDurationTest(rs.getString("duration_test"));

        st.setScores(rs.getBigDecimal("scores"));
        st.setPassedTest(rs.getObject("passed_test", Boolean.class));
        st.setDeleted(rs.getObject("is_deleted", Boolean.class));

        Timestamp createdAt = rs.getTimestamp("created_at");
        st.setCreatedAt(createdAt != null ? createdAt.toLocalDateTime() : null);

        Timestamp updatedAt = rs.getTimestamp("updated_at");
        st.setUpdatedAt(updatedAt != null ? updatedAt.toLocalDateTime() : null);

        st.setCandidateId(rs.getObject("candidate_id", UUID.class));

        return st;
    }
}
