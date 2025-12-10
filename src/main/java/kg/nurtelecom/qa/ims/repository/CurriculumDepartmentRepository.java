package kg.nurtelecom.qa.ims.repository;

import kg.nurtelecom.qa.ims.model.CurriculumDepartment;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CurriculumDepartmentRepository {
    List<CurriculumDepartment> findAll();
    Optional<CurriculumDepartment> findById(Long id);
    CurriculumDepartment insert(CurriculumDepartment dept);
    CurriculumDepartment update(Long id, CurriculumDepartment dept);
    void softDelete(Long id);
}
