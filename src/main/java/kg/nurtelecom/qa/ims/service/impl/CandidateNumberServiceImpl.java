package kg.nurtelecom.qa.ims.service.impl;

import kg.nurtelecom.qa.ims.dto.request.CandidateNumberRequestDto;
import kg.nurtelecom.qa.ims.dto.response.CandidateNumberResponseDto;
import kg.nurtelecom.qa.ims.mapper.CandidateNumberMapper;
import kg.nurtelecom.qa.ims.model.CandidateNumber;
import kg.nurtelecom.qa.ims.repository.CandidateNumberDao;
import kg.nurtelecom.qa.ims.service.CandidateNumberService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@Transactional
public class CandidateNumberServiceImpl implements CandidateNumberService {

    private final CandidateNumberDao candidateNumberDao;

    public CandidateNumberServiceImpl(CandidateNumberDao candidateNumberDao) {
        this.candidateNumberDao = candidateNumberDao;
    }

    @Override
    public List<CandidateNumberResponseDto> getAll() {
        return CandidateNumberMapper.toDtoList(candidateNumberDao.findAll());
    }

    @Override
    public CandidateNumberResponseDto getById(UUID id) {
        CandidateNumber entity = candidateNumberDao.findById(id)
                .orElseThrow(() -> new RuntimeException("CandidateNumber not found: " + id));
        return CandidateNumberMapper.toDto(entity);
    }

    @Override
    public CandidateNumberResponseDto create(CandidateNumberRequestDto dto) {
        if (dto.number() == null) {
            throw new IllegalArgumentException("number is required");
        }
        CandidateNumber saved = candidateNumberDao.insert(CandidateNumberMapper.toEntity(dto));
        return CandidateNumberMapper.toDto(saved);
    }

    @Override
    public CandidateNumberResponseDto update(UUID id, CandidateNumberRequestDto dto) {
        CandidateNumber current = candidateNumberDao.findById(id)
                .orElseThrow(() -> new RuntimeException("CandidateNumber not found: " + id));

        CandidateNumberMapper.updateEntityFromRequest(current, dto);
        CandidateNumber updated = candidateNumberDao.update(id, current);
        return CandidateNumberMapper.toDto(updated);
    }

    @Override
    public void delete(UUID id) {
        candidateNumberDao.delete(id);
    }
}
