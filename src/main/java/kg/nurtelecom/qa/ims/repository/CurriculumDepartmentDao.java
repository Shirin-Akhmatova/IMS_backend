package kg.nurtelecom.qa.ims.repository;

import kg.nurtelecom.qa.ims.model.CurriculumDepartment;

import java.util.List;
import java.util.Optional;

public interface CurriculumDepartmentDao {

    Optional<CurriculumDepartment> findById(Long id);
    List<CurriculumDepartment> findAll();
    CurriculumDepartment save(CurriculumDepartment curriculumDepartment);
    CurriculumDepartment update(Long id, CurriculumDepartment curriculumDepartment);
    void delete(Long id);
    void deleteAll();
}