package kg.nurtelecom.qa.ims.repository;

import kg.nurtelecom.qa.ims.model.Department;

import java.util.List;
import java.util.Optional;

public interface DepartmentDao {

    Department save(Department department);

    Optional<Department> findById(Long id);
    List<Department> findAll();

    Department update(Department department);

    void deleteById(Long id);

}
