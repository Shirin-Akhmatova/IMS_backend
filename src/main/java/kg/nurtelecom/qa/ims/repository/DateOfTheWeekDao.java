package kg.nurtelecom.qa.ims.repository;

import kg.nurtelecom.qa.ims.model.DateOfTheWeek;

import java.util.List;
import java.util.Optional;

public interface DateOfTheWeekDao {

    Optional<DateOfTheWeek> findById(Long id);
    List<DateOfTheWeek> findAll();
    DateOfTheWeek save(DateOfTheWeek dateOfTheWeek);
    DateOfTheWeek update(Long id, DateOfTheWeek dateOfTheWeek);
    void delete(Long id);
    void deleteAll();
}