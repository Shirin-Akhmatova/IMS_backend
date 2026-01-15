package kg.nurtelecom.qa.ims.mapper;

import kg.nurtelecom.qa.ims.model.CandidateNumber;
import org.springframework.jdbc.core.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.UUID;

public class CandidateNumberRowMapper implements RowMapper<CandidateNumber> {

    @Override
    public CandidateNumber mapRow(ResultSet rs, int rowNum) throws SQLException {
        CandidateNumber cn = new CandidateNumber();

        cn.setId(rs.getObject("id", UUID.class));
        cn.setNumber(rs.getObject("number", Integer.class));

        Timestamp dt = rs.getTimestamp("date_time");
        cn.setDateTime(dt != null ? dt.toLocalDateTime() : null);

        cn.setDeleted(rs.getObject("is_deleted", Boolean.class));

        Timestamp createdAt = rs.getTimestamp("created_at");
        cn.setCreatedAt(createdAt != null ? createdAt.toLocalDateTime() : null);

        Timestamp updatedAt = rs.getTimestamp("updated_at");
        cn.setUpdatedAt(updatedAt != null ? updatedAt.toLocalDateTime() : null);

        return cn;
    }
}
