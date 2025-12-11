package kg.nurtelecom.qa.ims.service.impl;

import kg.nurtelecom.qa.ims.model.CandidateNumber;
import kg.nurtelecom.qa.ims.repository.CandidateNumberRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CandidateServiceImpl {
    private final CandidateNumberRepository repository;

    public CandidateServiceImpl(CandidateNumberRepository repository) {
        this.repository = repository;
    }

    public List<CandidateNumber> getAll() {
        return repository.findAll();
    }

    public CandidateNumber getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("CandidateNumber not found: " + id));
    }

    public CandidateNumber create(CandidateNumber number) {
        return repository.insert(number);
    }

    public CandidateNumber update(Long id, CandidateNumber number) {
        return repository.update(id, number);
    }

    public void delete(Long id) {
        repository.softDelete(id);
    }
}
