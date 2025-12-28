package kg.nurtelecom.qa.ims.repository;

import kg.nurtelecom.qa.ims.model.InternTeam;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface InternTeamDao {

    List<InternTeam> findAll();

    Optional<InternTeam> findById(UUID id);

    InternTeam save(InternTeam team);

    InternTeam update(InternTeam team);

    boolean delete(UUID id);
}

