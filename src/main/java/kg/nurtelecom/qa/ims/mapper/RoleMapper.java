package kg.nurtelecom.qa.ims.mapper;

import kg.nurtelecom.qa.ims.dto.response.RoleResponse;
import kg.nurtelecom.qa.ims.model.Role;

public class RoleMapper {

    private RoleMapper() {
    }

    public static RoleResponse toResponse(Role role) {
        return new RoleResponse(
                role.getId(),
                role.getName()
        );
    }
}