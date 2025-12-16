package kg.nurtelecom.qa.ims.repository;

import kg.nurtelecom.qa.ims.model.Curriculum;
import java.util.List;
import java.util.Optional;

public interface CurriculumDao {
    List<Curriculum> findAll();
    Optional<Curriculum> findById(Long id);
    Curriculum save(Curriculum curriculum);
    void update(Long id, Curriculum curriculum);
    void delete(Long id);
    List<Curriculum> findByDepartmentId(Long departmentId);
}
