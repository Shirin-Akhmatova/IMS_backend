package kg.nurtelecom.qa.ims.mapper;

import kg.nurtelecom.qa.ims.model.Department;
import org.springframework.jdbc.core.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;

public class DepartmentRowMapper implements RowMapper<Department> {


    @Override
    public Department mapRow(ResultSet resultSet, int rowNum) throws SQLException{
        Department department =new Department();


        department.setId(resultSet.getLong("id"));
        department.setDepartmentTitle(resultSet.getString("department_title"));
        department.setDeleted(resultSet.getBoolean("is_deleted"));
        department.setCreatedAt(resultSet.getTimestamp("created_at").toLocalDateTime());
        department.setUpdatedAt(resultSet.getTimestamp("updated_at").toLocalDateTime());


        return department;
    }

}
