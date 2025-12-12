package kg.nurtelecom.qa.ims.service.impl;

import kg.nurtelecom.qa.ims.dto.CurriculumDto;
import kg.nurtelecom.qa.ims.dto.response.CurriculumResponse;
import kg.nurtelecom.qa.ims.model.Curriculum;
import kg.nurtelecom.qa.ims.repository.CurriculumRepository;
import kg.nurtelecom.qa.ims.service.CurriculumService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class CurriculumServiceImpl implements CurriculumService {

    private final CurriculumRepository curriculumRepository;

    public CurriculumServiceImpl(CurriculumRepository curriculumRepository) {
        this.curriculumRepository = curriculumRepository;
    }

    @Override
    public List<CurriculumResponse> getAll() {
        return curriculumRepository.findAll().stream()
                .map(CurriculumResponse::new)
                .collect(Collectors.toList());
    }

    @Override
    public List<CurriculumResponse> getByDepartmentId(Long departmentId) {
        return curriculumRepository.findByDepartmentId(departmentId).stream()
                .map(CurriculumResponse::new)
                .collect(Collectors.toList());
    }

    @Override
    public CurriculumResponse getById(Long id) {
        return curriculumRepository.findById(id)
                .map(CurriculumResponse::new)
                .orElseThrow(() -> new RuntimeException("Curriculum not found: " + id));
    }

    @Override
    public CurriculumResponse create(CurriculumDto dto) {
        if (dto.getDate() == null) {
            throw new IllegalArgumentException("Date is required");
        }

        Curriculum entity = dto.toEntity();
        Curriculum saved = curriculumRepository.insert(entity);
        return new CurriculumResponse(saved);
    }

    @Override
    public CurriculumResponse update(Long id, CurriculumDto dto) {
        Curriculum current = curriculumRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Curriculum not found: " + id));

        Curriculum entity = dto.toEntity();
        entity.setId(id);
        entity.setDeleted(current.getDeleted());

        Curriculum updated = curriculumRepository.update(id, entity);
        return new CurriculumResponse(updated);
    }

    @Override
    public void delete(Long id) {
        curriculumRepository.softDelete(id);
    }
}
