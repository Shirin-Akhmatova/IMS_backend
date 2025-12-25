package kg.nurtelecom.qa.ims.service.impl;

import kg.nurtelecom.qa.ims.dto.request.DepartmentRequestDto;
import kg.nurtelecom.qa.ims.dto.response.DepartmentResponseDto;
import kg.nurtelecom.qa.ims.mapper.DepartmentMapper;
import kg.nurtelecom.qa.ims.model.Department;
import kg.nurtelecom.qa.ims.repository.DepartmentDao;
import kg.nurtelecom.qa.ims.service.DepartmentService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class DepartmentServiceImpl implements DepartmentService {

    private static final Logger log = LoggerFactory.getLogger(DepartmentServiceImpl.class);
    private final DepartmentDao departmentDao;

    public DepartmentServiceImpl(DepartmentDao departmentDao){
        this.departmentDao = departmentDao;
    }

    @Override
    public List<DepartmentResponseDto> getAll() {
        log.debug("Fetching all departments");
        List<DepartmentResponseDto> departments = DepartmentMapper.toDtoList(departmentDao.findAll());
        log.info("Retrieved {} departments",  departments.size());
        return departments;
    }


    @Override
    public DepartmentResponseDto getById(UUID id) {
        log.debug("Fetching department by id: {}", id);
        Department department = departmentDao.findById(id)
                .orElseThrow(() -> {
                    log.error("Department with id: {} not found", id);
                    return new RuntimeException("Department not found with id: " + id);
                });
        return DepartmentMapper.toDto(department);
    }

    @Override
    public DepartmentResponseDto create(DepartmentRequestDto dto) {
        log.debug("Creating new department with title: {}", dto.departmentTitle());
        Department department = departmentDao.save(DepartmentMapper.toEntity(dto));
        log.info("Department created successfully with id: {}", department.getId());
        return DepartmentMapper.toDto(department);
    }


    @Override
    public DepartmentResponseDto update(UUID id, DepartmentRequestDto dto) {
        log.debug("Updating department with id: {}", id);
        Department department = departmentDao.findById(id)
                .orElseThrow(() -> {
                    log.error("Department not found for update with id: {}", id);
                    return new RuntimeException("Department not found with id: " + id);
                });

        DepartmentMapper.updateEntityFromRequest(department, dto);
        Department updatedDepartment = departmentDao.update(department);
        log.info("Department updated successfully: id={}, new title={}", id, dto.departmentTitle());
        return DepartmentMapper.toDto(updatedDepartment);
    }


    @Override
    public void delete(UUID id) {
        log.debug("Deleting department with id: {}", id);
        Department department = departmentDao.findById(id)
                .orElseThrow(() -> {
                    log.error("Department not found for deletion with id: {}", id);
                    return new RuntimeException("Department not found with id: " + id);
                });

        departmentDao.deleteById(id);
        log.info("Department deleted successfully: id={}, title={}", id, department.getDepartmentTitle());

    }
}
