package kg.nurtelecom.qa.ims.service.impl;

import kg.nurtelecom.qa.ims.dto.response.CandidateResponseDto;
import kg.nurtelecom.qa.ims.dto.request.CandidateRequestDto;
import kg.nurtelecom.qa.ims.mapper.CandidateMapper;
import kg.nurtelecom.qa.ims.model.Candidate;
import kg.nurtelecom.qa.ims.repository.CandidateDao;
import kg.nurtelecom.qa.ims.service.CandidateService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
public class CandidateServiceImpl implements CandidateService {

    private final CandidateDao candidateDao;

    public CandidateServiceImpl( CandidateDao candidateDao) {
        this.candidateDao = candidateDao;
    }

    @Override
    public List<CandidateResponseDto> getAllCandidates() {
        List<Candidate> candidates = candidateDao.findAll();
        return CandidateMapper.toDtoList(candidates);

    }

    @Override
    public CandidateResponseDto createCandidate(CandidateRequestDto requestDto) {

        Candidate candidate = CandidateMapper.fromRequestDto(requestDto);

        candidate.setId(UUID.randomUUID());
        candidate.setCreatedAt(LocalDateTime.now());
        candidate.setUpdatedAt(LocalDateTime.now());
        candidate.setDeleted(false);

        Candidate saved = candidateDao.save(candidate);

        return CandidateMapper.toDto(saved);
    }
}
