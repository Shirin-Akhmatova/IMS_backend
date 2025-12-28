package kg.nurtelecom.qa.ims.repository;

import kg.nurtelecom.qa.ims.model.Curriculum;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface CurriculumDao {
    List<Curriculum> findAll();

    Optional<Curriculum> findById(UUID id);

    Curriculum save(Curriculum curriculum);

    Curriculum update(UUID id, Curriculum curriculum);

    void delete(UUID id);

    List<Curriculum> findByDepartmentId(UUID departmentId);
}
