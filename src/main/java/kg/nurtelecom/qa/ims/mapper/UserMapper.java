package kg.nurtelecom.qa.ims.mapper;

import kg.nurtelecom.qa.ims.dto.request.UserRequestDto;
import kg.nurtelecom.qa.ims.dto.response.UserResponseDto;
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
                user.getRoleId()
        );
    }

    public static User toEntity(UserRequestDto userDto) {
        User user = new User();
        user.setFirstName(userDto.firstName());
        user.setLastName(userDto.lastName());
        user.setUsername(userDto.username());
        user.setPassword(userDto.password());
        user.setActive(userDto.active() != null ? userDto.active() : true);
        user.setRoleId(userDto.roleId());
        user.setCreatedAt(LocalDateTime.now());
        user.setUpdatedAt(LocalDateTime.now());
        return user;
    }

    public static User updateEntity(User existingUser, UserRequestDto userDto) {
        if (userDto.firstName() != null) {
            existingUser.setFirstName(userDto.firstName());
        }
        if (userDto.lastName() != null) {
            existingUser.setLastName(userDto.lastName());
        }
        if (userDto.username() != null) {
            existingUser.setUsername(userDto.username());
        }
        if (userDto.password() != null && !userDto.password().isEmpty()) {
            existingUser.setPassword(userDto.password());
        }
        if (userDto.active() != null) {
            existingUser.setActive(userDto.active());
        }
        if (userDto.roleId() != null) { // добавлена проверка
            existingUser.setRoleId(userDto.roleId());
        }
        existingUser.setUpdatedAt(LocalDateTime.now());
        return existingUser;
    }
}