package kg.nurtelecom.qa.ims.mapper;
import kg.nurtelecom.qa.ims.model.Role;
import kg.nurtelecom.qa.ims.model.User;
import org.springframework.jdbc.core.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.UUID;

public class UserRowMapper implements RowMapper<User> {
    @Override
    public User mapRow(ResultSet rs, int rowNum) throws SQLException {
        User user = new User();
        user.setId(rs.getObject("u_id", UUID.class));
        user.setFirstName(rs.getString("first_name"));
        user.setLastName(rs.getString("last_name"));
        user.setUsername(rs.getString("username"));
        user.setPassword(rs.getString("password"));
        user.setActive(rs.getBoolean("is_active"));
        user.setDeleted(rs.getBoolean("is_deleted"));
        user.setCreatedAt(rs.getTimestamp("u_created_at").toLocalDateTime());
        user.setUpdatedAt(rs.getTimestamp("u_updated_at").toLocalDateTime());

        UUID roleId = rs.getObject("r_id", UUID.class);
        if (roleId != null) {
            Role role = new Role();
            role.setId(roleId);
            role.setName(rs.getString("r_name"));
            role.setDeleted(rs.getBoolean("r_is_deleted"));
            role.setCreatedAt(rs.getTimestamp("r_created_at").toLocalDateTime());
            role.setUpdatedAt(rs.getTimestamp("r_updated_at").toLocalDateTime());
            user.setRole(role);
        }
        return user;
    }
}
