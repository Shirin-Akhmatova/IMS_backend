package kg.nurtelecom.qa.ims.repository;

import kg.nurtelecom.qa.ims.model.Candidate;

import java.util.List;
import java.util.UUID;
import java.util.Optional;

public interface CandidateDao {
    List<Candidate> findAll();

    Optional<Candidate> findById(UUID id);

    Candidate save(Candidate candidate);

    Candidate update(Candidate candidate);

    void deleteAll();

    void deleteById(UUID id);
}
