package kg.nurtelecom.qa.ims.service.impl;

import kg.nurtelecom.qa.ims.dto.request.SelectionTestRequestDto;
import kg.nurtelecom.qa.ims.dto.response.SelectionTestResponseDto;
import kg.nurtelecom.qa.ims.exception.EntityNotFoundException;
import kg.nurtelecom.qa.ims.mapper.SelectionTestMapper;
import kg.nurtelecom.qa.ims.model.SelectionTest;
import kg.nurtelecom.qa.ims.repository.SelectionTestDao;
import kg.nurtelecom.qa.ims.service.SelectionTestService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@Transactional
public class SelectionTestServiceImpl implements SelectionTestService {

    private static final Logger log = LoggerFactory.getLogger(SelectionTestServiceImpl.class);

    private final SelectionTestDao selectionTestDao;

    public SelectionTestServiceImpl(SelectionTestDao selectionTestDao) {
        this.selectionTestDao = selectionTestDao;
    }

    @Override
    public List<SelectionTestResponseDto> getAll() {
        log.info("[SelectionTestService] action=getAll - start");
        List<SelectionTestResponseDto> result = SelectionTestMapper.toDtoList(selectionTestDao.findAll());
        log.info("[SelectionTestService] action=getAll - success, count={}", result.size());
        return result;
    }

    @Override
    public SelectionTestResponseDto getById(UUID id) {
        log.info("[SelectionTestService] action=getById - start, id={}", id);

        SelectionTest entity = selectionTestDao.findById(id)
                .orElseThrow(() -> {
                    log.warn("[SelectionTestService] action=getById - not_found, id={}", id);
                    return new EntityNotFoundException("SelectionTest not found: ", id);
                });

        log.info("[SelectionTestService] action=getById - success, id={}", id);
        return SelectionTestMapper.toDto(entity);
    }

    @Override
    public SelectionTestResponseDto create(SelectionTestRequestDto dto) {
        log.info("[SelectionTestService] action=create - start, candidateId={}", dto.candidateId());

        SelectionTest saved = selectionTestDao.insert(SelectionTestMapper.toEntity(dto));

        log.info("[SelectionTestService] action=create - success, id={}, candidateId={}",
                saved.getId(), saved.getCandidateId());
        return SelectionTestMapper.toDto(saved);
    }

    @Override
    public SelectionTestResponseDto update(UUID id, SelectionTestRequestDto dto) {
        log.info("[SelectionTestService] action=update - start, id={}", id);

        SelectionTest current = selectionTestDao.findById(id)
                .orElseThrow(() -> {
                    log.warn("[SelectionTestService] action=update - not_found, id={}", id);
                    return new EntityNotFoundException("SelectionTest not found", id);
                });

        SelectionTestMapper.updateEntityFromRequest(current, dto);

        SelectionTest updated = selectionTestDao.update(id, current);

        log.info("[SelectionTestService] action=update - success, id={}", id);
        return SelectionTestMapper.toDto(updated);
    }

    @Override
    public void delete(UUID id) {
        log.info("[SelectionTestService] action=delete - start, id={}", id);

        selectionTestDao.findById(id)
                .orElseThrow(() -> {
                    log.warn("[SelectionTestService] action=delete - not_found, id={}", id);
                    return new EntityNotFoundException("SelectionTest not found", id);
                });

        selectionTestDao.delete(id);
        log.info("[SelectionTestService] action=delete - success, id={}", id);
    }
}
