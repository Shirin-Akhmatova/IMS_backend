package kg.nurtelecom.qa.ims.repository;

import kg.nurtelecom.qa.ims.model.CurriculumDepartment;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface CurriculumDepartmentDao {
    List<CurriculumDepartment> findAll();

    Optional<CurriculumDepartment> findById(UUID id);

    CurriculumDepartment save(CurriculumDepartment department);

    CurriculumDepartment update(UUID id, CurriculumDepartment department);

    void delete(UUID id);

    void deleteAll();
}
