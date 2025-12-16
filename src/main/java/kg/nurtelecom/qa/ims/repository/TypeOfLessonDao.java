package kg.nurtelecom.qa.ims.repository;

import kg.nurtelecom.qa.ims.model.TypeOfLesson;
import java.util.List;
import java.util.Optional;

public interface TypeOfLessonDao {
    List<TypeOfLesson> findAll();
    Optional<TypeOfLesson> findById(Long id);
    TypeOfLesson save(TypeOfLesson typeOfLesson);
    void update(Long id, TypeOfLesson typeOfLesson);
    void delete(Long id);
}
