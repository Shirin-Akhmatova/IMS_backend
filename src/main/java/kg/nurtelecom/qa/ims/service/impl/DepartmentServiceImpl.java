package kg.nurtelecom.qa.ims.service.impl;

import kg.nurtelecom.qa.ims.dto.request.DepartmentRequestDto;
import kg.nurtelecom.qa.ims.dto.response.DepartmentResponseDto;
import kg.nurtelecom.qa.ims.mapper.DepartmentMapper;
import kg.nurtelecom.qa.ims.model.Department;
import kg.nurtelecom.qa.ims.repository.DepartmentDao;
import kg.nurtelecom.qa.ims.service.DepartmentService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DepartmentServiceImpl implements DepartmentService {

    private final DepartmentDao departmentDao;

    public DepartmentServiceImpl(DepartmentDao departmentDao){
        this.departmentDao = departmentDao;
    }

    @Override
    public DepartmentResponseDto createDepartment(DepartmentRequestDto dto) {
        Department department = departmentDao.save(DepartmentMapper.toEntity(dto));
        return DepartmentMapper.toDto(department);
    }

    @Override
    public DepartmentResponseDto getDepartmentById(Long id) {
        Department department = departmentDao.findById(id)
                .orElseThrow(() -> new RuntimeException("Department not found with id: " + id));
        return DepartmentMapper.toDto(department);
    }

    @Override
    public List<DepartmentResponseDto> getAllDepartments() {
        return DepartmentMapper.toDtoList(departmentDao.findAll());
    }

    @Override
    public DepartmentResponseDto updateDepartment(Long id, DepartmentRequestDto dto) {

        Department department = departmentDao.findById(id)
                .orElseThrow(() -> new RuntimeException("Department not found with id: " + id));

        DepartmentMapper.updateEntityFromRequest(department, dto);
        return DepartmentMapper.toDto(departmentDao.update(department));
    }

    @Override
    public void deleteDepartment(Long id) {

        Department department = departmentDao.findById(id)
                .orElseThrow(() -> new RuntimeException("Department not found with id: " + id));

        departmentDao.deleteById(id);

    }
}
