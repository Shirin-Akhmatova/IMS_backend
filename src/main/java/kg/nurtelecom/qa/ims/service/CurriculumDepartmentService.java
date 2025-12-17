package kg.nurtelecom.qa.ims.service;

import kg.nurtelecom.qa.ims.dto.request.CurriculumDepartmentRequestDto;
import kg.nurtelecom.qa.ims.dto.response.CurriculumDepartmentResponseDto;

import java.util.List;
import java.util.UUID;

public interface CurriculumDepartmentService {
    List<CurriculumDepartmentResponseDto> getAll();
    CurriculumDepartmentResponseDto getById(UUID id);
    CurriculumDepartmentResponseDto create(CurriculumDepartmentRequestDto dto);
    CurriculumDepartmentResponseDto update(UUID id, CurriculumDepartmentRequestDto dto);
    void delete(UUID id);
    void deleteAll();
}
