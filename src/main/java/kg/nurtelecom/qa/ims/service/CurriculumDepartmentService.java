package kg.nurtelecom.qa.ims.service;

import kg.nurtelecom.qa.ims.dto.CurriculumDepartmentDto;
import kg.nurtelecom.qa.ims.dto.response.CurriculumDepartmentResponse;

import java.util.List;

public interface CurriculumDepartmentService {
    List<CurriculumDepartmentResponse> getAll();
    CurriculumDepartmentResponse getById(Long id);
    CurriculumDepartmentResponse create(CurriculumDepartmentDto dto);
    CurriculumDepartmentResponse update(Long id, CurriculumDepartmentDto dto);
    void delete(Long id);
}
