package kg.nurtelecom.qa.ims.service;

import kg.nurtelecom.qa.ims.dto.CurriculumDto;
import kg.nurtelecom.qa.ims.dto.response.CurriculumResponse;

import java.util.List;

public interface CurriculumService {
    List<CurriculumResponse> getAll();
    List<CurriculumResponse> getByDepartmentId(Long departmentId);
    CurriculumResponse getById(Long id);
    CurriculumResponse create(CurriculumDto dto);
    CurriculumResponse update(Long id, CurriculumDto dto);
    void delete(Long id);
}
