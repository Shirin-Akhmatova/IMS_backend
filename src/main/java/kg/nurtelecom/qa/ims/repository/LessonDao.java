package kg.nurtelecom.qa.ims.repository;

import kg.nurtelecom.qa.ims.model.Lesson;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface LessonDao {
    List<Lesson> findAll();

    Optional<Lesson> findById(UUID id);

    Lesson save(Lesson lesson);

    Lesson update(UUID id, Lesson lesson);

    void deleteAll();

    void deleteById(UUID id);
}