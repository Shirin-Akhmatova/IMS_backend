package kg.nurtelecom.qa.ims.service.impl;

import kg.nurtelecom.qa.ims.dto.request.DepartmentRequestDto;
import kg.nurtelecom.qa.ims.dto.response.DepartmentResponseDto;
import kg.nurtelecom.qa.ims.mapper.DepartmentMapper;
import kg.nurtelecom.qa.ims.model.Department;
import kg.nurtelecom.qa.ims.repository.DepartmentDao;
import kg.nurtelecom.qa.ims.service.DepartmentService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class DepartmentServiceImpl implements DepartmentService {

    private final DepartmentDao departmentDao;

    public DepartmentServiceImpl(DepartmentDao departmentDao){
        this.departmentDao = departmentDao;
    }

    @Override
    public List<DepartmentResponseDto> getAll() {
        return DepartmentMapper.toDtoList(departmentDao.findAll());
    }


    @Override
    public DepartmentResponseDto getById(UUID id) {
        Department department = departmentDao.findById(id)
                .orElseThrow(() -> new RuntimeException("Department not found with id: " + id));
        return DepartmentMapper.toDto(department);
    }

    @Override
    public DepartmentResponseDto create(DepartmentRequestDto dto) {
        Department department = departmentDao.save(DepartmentMapper.toEntity(dto));
        return DepartmentMapper.toDto(department);
    }


    @Override
    public DepartmentResponseDto update(UUID id, DepartmentRequestDto dto) {

        Department department = departmentDao.findById(id)
                .orElseThrow(() -> new RuntimeException("Department not found with id: " + id));

        DepartmentMapper.updateEntityFromRequest(department, dto);
        return DepartmentMapper.toDto(departmentDao.update(department));
    }


    @Override
    public void delete(UUID id) {

        Department department = departmentDao.findById(id)
                .orElseThrow(() -> new RuntimeException("Department not found with id: " + id));

        departmentDao.deleteById(id);

    }
}
