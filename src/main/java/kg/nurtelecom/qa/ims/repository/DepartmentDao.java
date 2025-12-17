package kg.nurtelecom.qa.ims.repository;

import kg.nurtelecom.qa.ims.model.Department;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface DepartmentDao {

    List<Department> findAll();
    Optional<Department> findById(UUID id);
    Department save(Department department);
    Department update(Department department);
    void deleteById(UUID id);

}
