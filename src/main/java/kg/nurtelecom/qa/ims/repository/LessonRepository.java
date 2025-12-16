package kg.nurtelecom.qa.ims.repository;

import kg.nurtelecom.qa.ims.model.Lesson;

import java.util.List;
import java.util.Optional;

public interface LessonRepository {

    Optional<Lesson> findById(Long id);
    List<Lesson> findAll();
    Lesson save(Lesson lesson);
    Lesson update(Long id, Lesson lesson);
    void delete(Long id);
    void deleteAll();
}
