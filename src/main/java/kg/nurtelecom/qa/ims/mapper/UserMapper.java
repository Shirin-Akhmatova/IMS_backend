package kg.nurtelecom.qa.ims.mapper;

import kg.nurtelecom.qa.ims.dto.request.UserRequestDto;
import kg.nurtelecom.qa.ims.dto.response.UserResponseDto;
import kg.nurtelecom.qa.ims.model.Role;
import kg.nurtelecom.qa.ims.model.User;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class UserMapper {

    public static List<UserResponseDto> toDtoList(List<User> users) {
        List<UserResponseDto> dtoList = new ArrayList<>();
        for (User user : users) {
            dtoList.add(toDto(user));
        }
        return dtoList;
    }

    public static UserResponseDto toDto(User user) {
        return new UserResponseDto(
                user.getId(),
                user.getFirstName(),
                user.getLastName(),
                user.getUsername(),
                user.isActive(),
                user.getCreatedAt(),
                user.getUpdatedAt(),
                user.getRole() != null ? RoleMapper.toDto(user.getRole()) : null
        );
    }

    public static User toEntity(UserRequestDto dto) {
        Role role = new Role();
        role.setId(dto.roleId());
        return new User(
                dto.firstName(),
                dto.lastName(),
                dto.username(),
                dto.password(),
                dto.active() != null ? dto.active() : true,
                role
        );
    }

    public static User updateEntity(User existing, UserRequestDto dto) {
        if (dto.firstName() != null) existing.setFirstName(dto.firstName());
        if (dto.lastName() != null) existing.setLastName(dto.lastName());
        if (dto.username() != null) existing.setUsername(dto.username());
        if (dto.active() != null) existing.setActive(dto.active());
        if (dto.roleId() != null) {
            Role role = new Role();
            role.setId(dto.roleId());
            existing.setRole(role);
        }
        existing.setUpdatedAt(LocalDateTime.now());
        return existing;
    }
}