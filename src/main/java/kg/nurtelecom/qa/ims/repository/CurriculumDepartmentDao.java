package kg.nurtelecom.qa.ims.repository;

import kg.nurtelecom.qa.ims.model.CurriculumDepartment;
import java.util.List;
import java.util.Optional;

public interface CurriculumDepartmentDao {
    List<CurriculumDepartment> findAll();
    Optional<CurriculumDepartment> findById(Long id);
    CurriculumDepartment save(CurriculumDepartment department);
    void update(Long id, CurriculumDepartment department);
    void delete(Long id);
}
