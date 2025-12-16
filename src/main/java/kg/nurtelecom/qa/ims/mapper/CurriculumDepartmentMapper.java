package kg.nurtelecom.qa.ims.mapper;

import kg.nurtelecom.qa.ims.dto.request.CurriculumDepartmentRequestDto;
import kg.nurtelecom.qa.ims.dto.response.CurriculumDepartmentResponseDto;
import kg.nurtelecom.qa.ims.model.CurriculumDepartment;

public class CurriculumDepartmentMapper {

    public static CurriculumDepartment toEntity(CurriculumDepartmentRequestDto dto) {
        CurriculumDepartment entity = new CurriculumDepartment();
        entity.setCdName(dto.getCdName());
        entity.setDeleted(false);
        return entity;
    }

    public static CurriculumDepartmentResponseDto toResponseDto(CurriculumDepartment entity) {
        if (entity == null) return null;

        CurriculumDepartmentResponseDto dto = new CurriculumDepartmentResponseDto();
        dto.setId(entity.getId());
        dto.setCdName(entity.getCdName());
        dto.setCreatedAt(entity.getCreatedAt());
        dto.setUpdatedAt(entity.getUpdatedAt());
        return dto;
    }
}
