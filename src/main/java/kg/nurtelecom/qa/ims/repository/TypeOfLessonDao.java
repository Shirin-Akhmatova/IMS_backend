package kg.nurtelecom.qa.ims.repository;

import kg.nurtelecom.qa.ims.model.TypeOfLesson;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface TypeOfLessonDao {
    List<TypeOfLesson> findAll();

    Optional<TypeOfLesson> findById(UUID id);

    TypeOfLesson save(TypeOfLesson typeOfLesson);

    TypeOfLesson update(UUID id, TypeOfLesson typeOfLesson);

    void delete(UUID id);
}
