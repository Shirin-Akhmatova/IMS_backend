package kg.nurtelecom.qa.ims.service;

import kg.nurtelecom.qa.ims.dto.request.CurriculumRequestDto;
import kg.nurtelecom.qa.ims.dto.response.CurriculumResponseDto;

import java.util.List;
import java.util.UUID;

public interface CurriculumService {
    List<CurriculumResponseDto> getAll();
    List<CurriculumResponseDto> getByDepartmentId(UUID departmentId);
    CurriculumResponseDto getById(UUID id);
    CurriculumResponseDto create(CurriculumRequestDto dto);
    CurriculumResponseDto update(UUID id, CurriculumRequestDto dto);
    void delete(UUID id);
}