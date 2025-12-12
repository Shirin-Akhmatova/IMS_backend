package kg.nurtelecom.qa.ims.mapper;

import kg.nurtelecom.qa.ims.dto.request.CreateUserRequest;
import kg.nurtelecom.qa.ims.dto.response.UserResponse;
import kg.nurtelecom.qa.ims.model.User;
import kg.nurtelecom.qa.ims.dto.response.RoleResponse;

import java.time.LocalDateTime;

public class UserMapper {

    private UserMapper() {
    }

    public static User toModel(CreateUserRequest request) {
        User user = new User();
        user.setFirstName(request.getFirstName());
        user.setLastName(request.getLastName());
        user.setUsername(request.getUsername());
        user.setPassword(request.getPassword());
        user.setRoleId(request.getRoleId());
        user.setActive(true);
        user.setDeleted(false);
        user.setCreatedAt(LocalDateTime.now());
        user.setUpdatedAt(LocalDateTime.now());
        return user;
    }

    public static UserResponse toResponse(User user, RoleResponse roleResponse) {
        return new UserResponse(
                user.getId(),
                user.getFirstName(),
                user.getLastName(),
                user.getUsername(),
                user.getActive(),
                roleResponse
        );
    }
}