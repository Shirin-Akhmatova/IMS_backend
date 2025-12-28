package kg.nurtelecom.qa.ims.service.impl;

import kg.nurtelecom.qa.ims.repository.CurriculumDepartmentDao;
import kg.nurtelecom.qa.ims.dto.request.CurriculumDepartmentRequestDto;
import kg.nurtelecom.qa.ims.dto.response.CurriculumDepartmentResponseDto;
import kg.nurtelecom.qa.ims.exception.EntityNotFoundException;
import kg.nurtelecom.qa.ims.mapper.CurriculumDepartmentMapper;
import kg.nurtelecom.qa.ims.model.CurriculumDepartment;
import kg.nurtelecom.qa.ims.service.CurriculumDepartmentService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@Transactional
public class CurriculumDepartmentServiceImpl implements CurriculumDepartmentService {

    private final CurriculumDepartmentDao curriculumDepartmentDao;

    public CurriculumDepartmentServiceImpl(CurriculumDepartmentDao curriculumDepartmentDao) {
        this.curriculumDepartmentDao = curriculumDepartmentDao;
    }

    @Override
    public List<CurriculumDepartmentResponseDto> getAll() {
        return curriculumDepartmentDao.findAll().stream()
                .map(CurriculumDepartmentMapper::toResponseDto)
                .collect(Collectors.toList());
    }

    @Override
    public CurriculumDepartmentResponseDto getById(UUID id) {
        CurriculumDepartment department = curriculumDepartmentDao.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Curriculum department not found", id));
        return CurriculumDepartmentMapper.toResponseDto(department);
    }

    @Override
    public CurriculumDepartmentResponseDto create(CurriculumDepartmentRequestDto dto) {
        CurriculumDepartment entity = CurriculumDepartmentMapper.toEntity(dto);
        CurriculumDepartment saved = curriculumDepartmentDao.save(entity);
        return CurriculumDepartmentMapper.toResponseDto(saved);
    }

    @Override
    public CurriculumDepartmentResponseDto update(UUID id, CurriculumDepartmentRequestDto dto) {
        CurriculumDepartment current = curriculumDepartmentDao.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Curriculum department not found", id));

        CurriculumDepartment entity = CurriculumDepartmentMapper.toEntity(dto);
        entity.setId(id);
        entity.setDeleted(current.getDeleted());
        entity.setCreatedAt(current.getCreatedAt());

        CurriculumDepartment updated = curriculumDepartmentDao.update(id, entity);
        return CurriculumDepartmentMapper.toResponseDto(updated);
    }

    @Override
    public void delete(UUID id) {
        curriculumDepartmentDao.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Curriculum department not found", id));
        curriculumDepartmentDao.delete(id);
    }

    @Override
    public void deleteAll() {
        curriculumDepartmentDao.deleteAll();
    }
}
