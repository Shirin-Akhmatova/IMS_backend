package kg.nurtelecom.qa.ims.mapper;

import kg.nurtelecom.qa.ims.model.InternRole;
import org.jspecify.annotations.Nullable;
import org.springframework.jdbc.core.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.UUID;

public class InternRoleRowMapper implements RowMapper<InternRole> {
    @Override
    public InternRole mapRow(ResultSet resultSet, int rowNum) throws SQLException {

        InternRole internRole = new InternRole();
        internRole.setId(resultSet.getObject("id", UUID.class));
        internRole.setName(resultSet.getString("name"));
        internRole.setDeleted(resultSet.getBoolean("is_deleted"));
        internRole.setCreatedAt(resultSet.getTimestamp("created_at").toLocalDateTime());
        internRole.setUpdatedAt(resultSet.getTimestamp("updated_at").toLocalDateTime());


        return internRole;
    }
}
