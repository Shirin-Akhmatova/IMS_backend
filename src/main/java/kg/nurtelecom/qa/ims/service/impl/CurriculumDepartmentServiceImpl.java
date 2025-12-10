package kg.nurtelecom.qa.ims.service.impl;

import kg.nurtelecom.qa.ims.dto.CurriculumDepartmentDto;
import kg.nurtelecom.qa.ims.dto.response.CurriculumDepartmentResponse;
import kg.nurtelecom.qa.ims.model.CurriculumDepartment;
import kg.nurtelecom.qa.ims.repository.CurriculumDepartmentRepository;
import kg.nurtelecom.qa.ims.service.CurriculumDepartmentService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class CurriculumDepartmentServiceImpl implements CurriculumDepartmentService {

    private final CurriculumDepartmentRepository curriculumDepartmentRepository;

    public CurriculumDepartmentServiceImpl(CurriculumDepartmentRepository curriculumDepartmentRepository) {
        this.curriculumDepartmentRepository = curriculumDepartmentRepository;
    }

    @Override
    public List<CurriculumDepartmentResponse> getAll() {
        return curriculumDepartmentRepository.findAll().stream()
                .map(CurriculumDepartmentResponse::new)
                .collect(Collectors.toList());
    }

    @Override
    public CurriculumDepartmentResponse getById(Long id) {
        return curriculumDepartmentRepository.findById(id)
                .map(CurriculumDepartmentResponse::new)
                .orElseThrow(() -> new RuntimeException("CurriculumDepartment not found: " + id));
    }

    @Override
    public CurriculumDepartmentResponse create(CurriculumDepartmentDto dto) {
        if (dto.getCdName() == null || dto.getCdName().isBlank()) {
            throw new IllegalArgumentException("Department name (cdName) is required");
        }
        CurriculumDepartment entity = dto.toEntity();
        CurriculumDepartment saved = curriculumDepartmentRepository.insert(entity);
        return new CurriculumDepartmentResponse(saved);
    }

    @Override
    public CurriculumDepartmentResponse update(Long id, CurriculumDepartmentDto dto) {
        CurriculumDepartment current = curriculumDepartmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("CurriculumDepartment not found: " + id));

        CurriculumDepartment entity = dto.toEntity();
        entity.setId(id);
        entity.setDeleted(current.getDeleted());

        CurriculumDepartment updated = curriculumDepartmentRepository.update(id, entity);
        return new CurriculumDepartmentResponse(updated);
    }

    @Override
    public void delete(Long id) {
        curriculumDepartmentRepository.softDelete(id);
    }
}
