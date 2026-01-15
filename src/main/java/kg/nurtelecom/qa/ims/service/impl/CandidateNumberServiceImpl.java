package kg.nurtelecom.qa.ims.service.impl;

import kg.nurtelecom.qa.ims.dto.request.CandidateNumberRequestDto;
import kg.nurtelecom.qa.ims.dto.response.CandidateNumberResponseDto;
import kg.nurtelecom.qa.ims.exception.EntityNotFoundException;
import kg.nurtelecom.qa.ims.mapper.CandidateNumberMapper;
import kg.nurtelecom.qa.ims.model.CandidateNumber;
import kg.nurtelecom.qa.ims.repository.CandidateNumberDao;
import kg.nurtelecom.qa.ims.service.CandidateNumberService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@Transactional
public class CandidateNumberServiceImpl implements CandidateNumberService {

    private static final Logger log = LoggerFactory.getLogger(CandidateNumberServiceImpl.class);

    private final CandidateNumberDao candidateNumberDao;

    public CandidateNumberServiceImpl(CandidateNumberDao candidateNumberDao) {
        this.candidateNumberDao = candidateNumberDao;
    }

    @Override
    public List<CandidateNumberResponseDto> getAll() {
        log.info("[CandidateNumberService] action=getAll - start");
        List<CandidateNumberResponseDto> result =
                CandidateNumberMapper.toDtoList(candidateNumberDao.findAll());
        log.info("[CandidateNumberService] action=getAll - success, count={}", result.size());
        return result;
    }

    @Override
    public CandidateNumberResponseDto getById(UUID id) {
        log.info("[CandidateNumberService] action=getById - start, id={}", id);

        CandidateNumber entity = candidateNumberDao.findById(id)
                .orElseThrow(() -> {
                    log.warn("[CandidateNumberService] action=getById - not_found, id={}", id);
                    return new EntityNotFoundException("CandidateNumber not found", id);
                });

        log.info("[CandidateNumberService] action=getById - success, id={}", id);
        return CandidateNumberMapper.toDto(entity);
    }

    @Override
    public CandidateNumberResponseDto create(CandidateNumberRequestDto dto) {
        log.info("[CandidateNumberService] action=create - start, number={}, dateTime={}",
                dto.number(), dto.dateTime());

        CandidateNumber saved = candidateNumberDao.insert(CandidateNumberMapper.toEntity(dto));

        log.info("[CandidateNumberService] action=create - success, id={}", saved.getId());
        return CandidateNumberMapper.toDto(saved);
    }

    @Override
    public CandidateNumberResponseDto update(UUID id, CandidateNumberRequestDto dto) {
        log.info("[CandidateNumberService] action=update - start, id={}", id);

        CandidateNumber current = candidateNumberDao.findById(id)
                .orElseThrow(() -> {
                    log.warn("[CandidateNumberService] action=update - not_found, id={}", id);
                    return new EntityNotFoundException("CandidateNumber not found", id);
                });

        CandidateNumberMapper.updateEntityFromRequest(current, dto);
        CandidateNumber updated = candidateNumberDao.update(id, current);

        log.info("[CandidateNumberService] action=update - success, id={}", id);
        return CandidateNumberMapper.toDto(updated);
    }

    @Override
    public void delete(UUID id) {
        log.info("[CandidateNumberService] action=delete - start, id={}", id);

        candidateNumberDao.findById(id)
                .orElseThrow(() -> {
                    log.warn("[CandidateNumberService] action=delete - not_found, id={}", id);
                    return new EntityNotFoundException("CandidateNumber not found", id);
                });

        candidateNumberDao.delete(id);
        log.info("[CandidateNumberService] action=delete - success, id={}", id);
    }
}
