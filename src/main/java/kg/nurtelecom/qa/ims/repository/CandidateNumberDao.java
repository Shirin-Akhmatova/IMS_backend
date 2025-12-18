package kg.nurtelecom.qa.ims.repository;

import kg.nurtelecom.qa.ims.model.CandidateNumber;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface CandidateNumberDao {

    List<CandidateNumber> findAll();

    Optional<CandidateNumber> findById(UUID id);

    CandidateNumber insert(CandidateNumber candidateNumber);

    CandidateNumber update(UUID id, CandidateNumber candidateNumber);

    void delete(UUID id);
}
