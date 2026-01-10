package kg.nurtelecom.qa.ims.mapper;

import kg.nurtelecom.qa.ims.dto.request.RoleRequestDto;
import kg.nurtelecom.qa.ims.dto.response.RoleResponseDto;
import kg.nurtelecom.qa.ims.model.Role;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class RoleMapper {

    public static List<RoleResponseDto> toDtoList(List<Role> roles) {
        List<RoleResponseDto> dtoList = new ArrayList<>();
        for (Role role : roles) {
            dtoList.add(toDto(role));
        }
        return dtoList;
    }

    public static RoleResponseDto toDto(Role role) {
        return new RoleResponseDto(
                role.getId(),
                role.getName(),
                role.getCreatedAt(),
                role.getUpdatedAt()
        );
    }

    public static Role toEntity(RoleRequestDto roleDto) {
        Role role = new Role();
        role.setName(roleDto.name());
        role.setCreatedAt(LocalDateTime.now());
        role.setUpdatedAt(LocalDateTime.now());
        return role;
    }

    public static Role updateEntity(Role existingRole, RoleRequestDto roleDto) {
        existingRole.setName(roleDto.name());
        existingRole.setUpdatedAt(LocalDateTime.now());
        return existingRole;
    }
}