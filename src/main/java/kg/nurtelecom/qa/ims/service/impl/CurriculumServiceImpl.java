package kg.nurtelecom.qa.ims.service.impl;

import kg.nurtelecom.qa.ims.repository.CurriculumDao;
import kg.nurtelecom.qa.ims.dto.request.CurriculumRequestDto;
import kg.nurtelecom.qa.ims.dto.response.CurriculumResponseDto;
import kg.nurtelecom.qa.ims.exception.EntityNotFoundException;
import kg.nurtelecom.qa.ims.mapper.CurriculumMapper;
import kg.nurtelecom.qa.ims.model.Curriculum;
import kg.nurtelecom.qa.ims.service.CurriculumService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@Transactional
public class CurriculumServiceImpl implements CurriculumService {

    private final CurriculumDao curriculumDao;

    public CurriculumServiceImpl(CurriculumDao curriculumDao) {
        this.curriculumDao = curriculumDao;
    }

    @Override
    public List<CurriculumResponseDto> getAll() {
        return curriculumDao.findAll().stream()
                .map(CurriculumMapper::toResponseDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<CurriculumResponseDto> getByDepartmentId(UUID departmentId) {
        return curriculumDao.findByDepartmentId(departmentId).stream()
                .map(CurriculumMapper::toResponseDto)
                .collect(Collectors.toList());
    }

    @Override
    public CurriculumResponseDto getById(UUID id) {
        Curriculum curriculum = curriculumDao.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Curriculum not found", id));
        return CurriculumMapper.toResponseDto(curriculum);
    }

    @Override
    public CurriculumResponseDto create(CurriculumRequestDto dto) {
        Curriculum entity = CurriculumMapper.toEntity(dto);
        Curriculum saved = curriculumDao.save(entity);
        return CurriculumMapper.toResponseDto(saved);
    }

    @Override
    public CurriculumResponseDto update(UUID id, CurriculumRequestDto dto) {
        Curriculum current = curriculumDao.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Curriculum not found", id));

        Curriculum entity = CurriculumMapper.toEntity(dto);
        entity.setId(id);
        entity.setDeleted(current.getDeleted());
        entity.setCreatedAt(current.getCreatedAt());

        Curriculum updated = curriculumDao.update(id, entity);
        return CurriculumMapper.toResponseDto(updated);
    }

    @Override
    public void delete(UUID id) {
        curriculumDao.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Curriculum not found", id));
        curriculumDao.delete(id);
    }
}
