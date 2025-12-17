package kg.nurtelecom.qa.ims.mapper;

import kg.nurtelecom.qa.ims.dto.request.CurriculumDepartmentRequestDto;
import kg.nurtelecom.qa.ims.dto.response.CurriculumDepartmentResponseDto;
import kg.nurtelecom.qa.ims.model.CurriculumDepartment;

import java.util.ArrayList;
import java.util.List;

public class CurriculumDepartmentMapper {

    public static List<CurriculumDepartmentResponseDto> toDtoList(List<CurriculumDepartment> departments) {
        List<CurriculumDepartmentResponseDto> dtoList = new ArrayList<>();

        for (CurriculumDepartment department : departments) {
            dtoList.add(toResponseDto(department));
        }
        return dtoList;
    }

    public static CurriculumDepartmentResponseDto toResponseDto(CurriculumDepartment department) {
        return new CurriculumDepartmentResponseDto(
                department.getId(),
                department.getCdName(),
                department.getCreatedAt(),
                department.getUpdatedAt()
        );
    }

    public static CurriculumDepartment toEntity(CurriculumDepartmentRequestDto dto) {
        CurriculumDepartment entity = new CurriculumDepartment();
        entity.setCdName(dto.cdName());
        entity.setDeleted(false);
        return entity;
    }

    public static CurriculumDepartment toEntity(CurriculumDepartmentResponseDto dto) {
        CurriculumDepartment entity = new CurriculumDepartment();
        entity.setId(dto.id());
        entity.setCdName(dto.cdName());
        entity.setCreatedAt(dto.createdAt());
        entity.setUpdatedAt(dto.updatedAt());
        entity.setDeleted(false);
        return entity;
    }
}
