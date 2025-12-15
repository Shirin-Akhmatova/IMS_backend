package kg.nurtelecom.qa.ims.service;

import kg.nurtelecom.qa.ims.dto.request.CurriculumRequestDto;
import kg.nurtelecom.qa.ims.dto.response.CurriculumResponseDto;
import java.util.List;

public interface CurriculumService {
    List<CurriculumResponseDto> getAll();
    List<CurriculumResponseDto> getByDepartmentId(Long departmentId);
    CurriculumResponseDto getById(Long id);
    CurriculumResponseDto create(CurriculumRequestDto dto);
    CurriculumResponseDto update(Long id, CurriculumRequestDto dto);
    void delete(Long id);
}
