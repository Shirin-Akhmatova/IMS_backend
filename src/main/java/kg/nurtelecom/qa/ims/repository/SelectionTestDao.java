package kg.nurtelecom.qa.ims.repository;

import kg.nurtelecom.qa.ims.model.SelectionTest;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface SelectionTestDao {

    List<SelectionTest> findAll();

    Optional<SelectionTest> findById(UUID id);

    SelectionTest insert(SelectionTest selectionTest);

    SelectionTest update(UUID id, SelectionTest selectionTest);

    void delete(UUID id);
}