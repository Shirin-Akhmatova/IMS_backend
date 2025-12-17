package kg.nurtelecom.qa.ims.mapper;

import kg.nurtelecom.qa.ims.dto.request.InternRoleRequestDto;
import kg.nurtelecom.qa.ims.dto.response.InternRoleResponseDto;
import kg.nurtelecom.qa.ims.model.InternRole;

import java.util.ArrayList;
import java.util.List;

public class InternRoleMapper {

    public static InternRole toEntity(InternRoleRequestDto request){
        InternRole internRole = new InternRole();
        internRole.setName(request.name());
        internRole.setDeleted(false);
        return internRole;
    }

    public static InternRoleResponseDto toDto(InternRole internRole){
        return new InternRoleResponseDto(
                internRole.getId(),
                internRole.getName(),
                internRole.getCreatedAt(),
                internRole.getUpdatedAt()
        );
    }

    public static List<InternRoleResponseDto> toDtoList(List<InternRole> internRoles){

        List<InternRoleResponseDto> dtoList = new ArrayList<>();

        for(InternRole internRole : internRoles){
            dtoList.add(toDto(internRole));
        }
        return dtoList;
    }

    public static void updateEntityFromRequest(InternRole internRole, InternRoleRequestDto dto){
        if(dto.name() != null){
            internRole.setName(dto.name());
        }
    }
}
