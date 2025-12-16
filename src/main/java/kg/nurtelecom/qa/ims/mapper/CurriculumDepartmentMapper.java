package kg.nurtelecom.qa.ims.mapper;

import kg.nurtelecom.qa.ims.dto.request.CurriculumDepartmentRequestDto;
import kg.nurtelecom.qa.ims.dto.response.CurriculumDepartmentResponseDto;
import kg.nurtelecom.qa.ims.model.CurriculumDepartment;

import java.time.LocalDateTime;

public class CurriculumDepartmentMapper {

    public static CurriculumDepartment toEntity(CurriculumDepartmentRequestDto dto) {
        CurriculumDepartment entity = new CurriculumDepartment();
        entity.setCdName(dto.getCdName());
        entity.setDeleted(false);
        entity.setCreatedAt(LocalDateTime.now());
        entity.setUpdatedAt(LocalDateTime.now());
        return entity;
    }

    public static CurriculumDepartmentResponseDto toDto(CurriculumDepartment entity) {
        CurriculumDepartmentResponseDto dto = new CurriculumDepartmentResponseDto();
        dto.setId(entity.getId());
        dto.setCdName(entity.getCdName());
        dto.setDeleted(entity.getDeleted());
        dto.setCreatedAt(entity.getCreatedAt());
        dto.setUpdatedAt(entity.getUpdatedAt());
        return dto;
    }

    public static void updateEntity(CurriculumDepartment entity, CurriculumDepartmentRequestDto dto) {
        entity.setCdName(dto.getCdName());
        entity.setUpdatedAt(LocalDateTime.now());
    }
}