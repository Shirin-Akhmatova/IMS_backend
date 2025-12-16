package kg.nurtelecom.qa.ims.service.impl;

import kg.nurtelecom.qa.ims.dto.request.CandidateNumberRequestDto;
import kg.nurtelecom.qa.ims.dto.response.CandidateNumberResponseDto;
import kg.nurtelecom.qa.ims.mapper.CandidateNumberMapper;
import kg.nurtelecom.qa.ims.model.CandidateNumber;
import kg.nurtelecom.qa.ims.repository.CandidateNumberRepository;
import kg.nurtelecom.qa.ims.service.CandidateNumberService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class CandidateNumberServiceImpl implements CandidateNumberService {

    private final CandidateNumberRepository candidateNumberRepository;

    public CandidateNumberServiceImpl(CandidateNumberRepository candidateNumberRepository) {
        this.candidateNumberRepository = candidateNumberRepository;
    }

    @Override
    public List<CandidateNumberResponseDto> getAll() {
        return CandidateNumberMapper.toDtoList(candidateNumberRepository.findAll());
    }

    @Override
    public CandidateNumberResponseDto getById(Long id) {
        CandidateNumber entity = candidateNumberRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("CandidateNumber not found: " + id));
        return CandidateNumberMapper.toDto(entity);
    }

    @Override
    public CandidateNumberResponseDto create(CandidateNumberRequestDto dto) {
        if (dto.number() == null) {
            throw new IllegalArgumentException("number is required");
        }
        CandidateNumber saved = candidateNumberRepository.insert(CandidateNumberMapper.toEntity(dto));
        return CandidateNumberMapper.toDto(saved);
    }

    @Override
    public CandidateNumberResponseDto update(Long id, CandidateNumberRequestDto dto) {
        CandidateNumber current = candidateNumberRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("CandidateNumber not found: " + id));

        CandidateNumberMapper.updateEntityFromRequest(current, dto);
        CandidateNumber updated = candidateNumberRepository.update(id, current);
        return CandidateNumberMapper.toDto(updated);
    }

    @Override
    public void delete(Long id) {
        candidateNumberRepository.softDelete(id);
    }
}
