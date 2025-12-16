package kg.nurtelecom.qa.ims.service.impl;

import kg.nurtelecom.qa.ims.dto.response.CandidateResponseDto;
import kg.nurtelecom.qa.ims.repository.CandidateDao;
import kg.nurtelecom.qa.ims.service.CandidateService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CandidateServiceImpl implements CandidateService {

    private final CandidateDao candidateDao;

    public CandidateServiceImpl(CandidateDao candidateDao) {
        this.candidateDao = candidateDao;
    }

    @Override
    public List<CandidateResponseDto> getAllCandidates() {
        // В dev сейчас заглушка. Если в CandidateDao есть метод — замени на него.
        return List.of();
    }
}