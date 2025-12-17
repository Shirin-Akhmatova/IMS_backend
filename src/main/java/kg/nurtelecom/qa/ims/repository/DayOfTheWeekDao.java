package kg.nurtelecom.qa.ims.repository;

import kg.nurtelecom.qa.ims.model.DayOfTheWeek;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface DayOfTheWeekDao {

    List<DayOfTheWeek> findAll();

    Optional<DayOfTheWeek> findById(UUID id);

    DayOfTheWeek save(DayOfTheWeek dayOfTheWeek);

    DayOfTheWeek update(UUID id, DayOfTheWeek dayOfTheWeek);

    void deleteAll();

    void delete(UUID id);
}
