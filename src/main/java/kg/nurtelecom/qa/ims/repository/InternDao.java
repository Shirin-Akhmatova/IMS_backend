package kg.nurtelecom.qa.ims.repository;

import kg.nurtelecom.qa.ims.model.Intern;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface InternDao {

    List<Intern> findAll();

    Optional<Intern> findById(UUID id);

    Intern save(Intern intern);

    Intern update(Intern intern);

    boolean updateTeam(UUID internId, UUID teamId);

    boolean exclude(UUID internId);

     boolean delete(UUID id);
}
