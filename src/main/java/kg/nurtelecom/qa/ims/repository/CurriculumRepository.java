package kg.nurtelecom.qa.ims.repository;

import kg.nurtelecom.qa.ims.model.Curriculum;

import java.util.List;
import java.util.Map;
import java.util.Optional;

public interface CurriculumRepository {
    List<Curriculum> findAll();
    Optional<Curriculum> findById(Long id);
    Curriculum insert(Curriculum curriculum);
    Curriculum update(Long id, Curriculum curriculum);
    void softDelete(Long id);
    List<Curriculum> findByDepartmentId(Long departmentId);
    List<Curriculum> findBySql(String sql, Map<String, Object> params);
}
