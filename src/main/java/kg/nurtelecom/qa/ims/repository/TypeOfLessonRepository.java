package kg.nurtelecom.qa.ims.repository;

import kg.nurtelecom.qa.ims.model.TypeOfLesson;

import java.util.List;
import java.util.Map;
import java.util.Optional;

public interface TypeOfLessonRepository {
    List<TypeOfLesson> findAll();
    Optional<TypeOfLesson> findById(Long id);
    TypeOfLesson insert(TypeOfLesson type);
    TypeOfLesson update(Long id, TypeOfLesson type);
    void softDelete(Long id);
    List<TypeOfLesson> findBySql(String sql, Map<String, Object> params);
}
