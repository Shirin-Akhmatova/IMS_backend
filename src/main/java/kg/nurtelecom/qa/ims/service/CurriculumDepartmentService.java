package kg.nurtelecom.qa.ims.service;

import kg.nurtelecom.qa.ims.dto.request.CurriculumDepartmentRequestDto;
import kg.nurtelecom.qa.ims.dto.response.CurriculumDepartmentResponseDto;
import java.util.List;

public interface CurriculumDepartmentService {
    List<CurriculumDepartmentResponseDto> getAll();
    CurriculumDepartmentResponseDto getById(Long id);
    CurriculumDepartmentResponseDto create(CurriculumDepartmentRequestDto dto);
    CurriculumDepartmentResponseDto update(Long id, CurriculumDepartmentRequestDto dto);
    void delete(Long id);
    void deleteAll();
}
