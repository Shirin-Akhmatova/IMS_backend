package kg.nurtelecom.qa.ims.service.impl;

import kg.nurtelecom.qa.ims.dto.request.CurriculumDepartmentRequestDto;
import kg.nurtelecom.qa.ims.dto.response.CurriculumDepartmentResponseDto;
import kg.nurtelecom.qa.ims.mapper.CurriculumDepartmentMapper;
import kg.nurtelecom.qa.ims.model.CurriculumDepartment;
import kg.nurtelecom.qa.ims.repository.CurriculumDepartmentDao;
import kg.nurtelecom.qa.ims.service.CurriculumDepartmentService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CurriculumDepartmentServiceImpl implements CurriculumDepartmentService {

    private final CurriculumDepartmentDao curriculumDepartmentDao;

    public CurriculumDepartmentServiceImpl(CurriculumDepartmentDao curriculumDepartmentDao) {
        this.curriculumDepartmentDao = curriculumDepartmentDao;
    }

    @Override
    public CurriculumDepartmentResponseDto getById(Long id) {
        CurriculumDepartment entity = curriculumDepartmentDao.findById(id)
                .orElseThrow(() -> new RuntimeException("CurriculumDepartment not found"));
        return CurriculumDepartmentMapper.toDto(entity);
    }

    @Override
    public List<CurriculumDepartmentResponseDto> findAll() {
        return curriculumDepartmentDao.findAll().stream()
                .map(CurriculumDepartmentMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public CurriculumDepartmentResponseDto save(CurriculumDepartmentRequestDto dto) {
        CurriculumDepartment entity = CurriculumDepartmentMapper.toEntity(dto);
        CurriculumDepartment saved = curriculumDepartmentDao.save(entity);
        return CurriculumDepartmentMapper.toDto(saved);
    }

    @Override
    public CurriculumDepartmentResponseDto update(Long id, CurriculumDepartmentRequestDto dto) {
        CurriculumDepartment entity = curriculumDepartmentDao.findById(id)
                .orElseThrow(() -> new RuntimeException("CurriculumDepartment not found"));
        CurriculumDepartmentMapper.updateEntity(entity, dto);
        CurriculumDepartment updated = curriculumDepartmentDao.update(id, entity);
        return CurriculumDepartmentMapper.toDto(updated);
    }

    @Override
    public void delete(Long id) {
        if (curriculumDepartmentDao.findById(id).isEmpty()) {
            throw new RuntimeException("CurriculumDepartment not found");
        }
        curriculumDepartmentDao.delete(id);
    }

    @Override
    public void deleteAll() {
        curriculumDepartmentDao.deleteAll();
    }
}