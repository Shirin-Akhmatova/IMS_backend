package kg.nurtelecom.qa.ims.service.impl;

import kg.nurtelecom.qa.ims.dto.request.InternRoleHistoryAssignRequestDto;
import kg.nurtelecom.qa.ims.dto.request.InternRoleHistoryEndRequestDto;
import kg.nurtelecom.qa.ims.dto.response.InternRoleHistoryResponseDto;
import kg.nurtelecom.qa.ims.exception.EntityNotFoundException;
import kg.nurtelecom.qa.ims.mapper.InternRoleHistoryMapper;
import kg.nurtelecom.qa.ims.model.Intern;
import kg.nurtelecom.qa.ims.model.InternRole;
import kg.nurtelecom.qa.ims.model.InternRoleHistory;
import kg.nurtelecom.qa.ims.repository.InternDao;
import kg.nurtelecom.qa.ims.repository.InternRoleDao;
import kg.nurtelecom.qa.ims.repository.InternRoleHistoryDao;
import kg.nurtelecom.qa.ims.service.InternRoleHistoryService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class InternRoleHistoryServiceImpl implements InternRoleHistoryService {

    private static final Logger log = LoggerFactory.getLogger(InternRoleHistoryServiceImpl.class);
    private final InternRoleHistoryDao internRoleHistoryDao;
    private final InternDao internDao;
    private final InternRoleDao internRoleDao;

    public InternRoleHistoryServiceImpl(InternRoleHistoryDao internRoleHistoryDao, InternDao internDao, InternRoleDao internRoleDao) {
        this.internRoleHistoryDao = internRoleHistoryDao;
        this.internDao = internDao;
        this.internRoleDao = internRoleDao;
    }

    @Override
    public List<InternRoleHistoryResponseDto> getAllHistory() {
        log.debug("Fetching all intern role history records");
        List<InternRoleHistoryResponseDto> internRoleHistories = InternRoleHistoryMapper.toDtoList(internRoleHistoryDao.findAll());
        log.info("Retrieved {} intern role history records", internRoleHistories.size());
        return internRoleHistories;
    }

    @Override
    public InternRoleHistoryResponseDto getById(UUID id) {
        log.debug("Fetching intern role history by id: {}", id);
        InternRoleHistory internRoleHistory = internRoleHistoryDao.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Intern role history not found with id ", id));
        log.info("Found intern role history: id={}", id);
        return InternRoleHistoryMapper.toDto(internRoleHistory);
    }

    @Override
    public List<InternRoleHistoryResponseDto> getHistoryByInternId(UUID internId) {
        log.debug("Fetching role history for intern: {}", internId);
        List<InternRoleHistoryResponseDto> internRoleHistories = InternRoleHistoryMapper.toDtoList(
                internRoleHistoryDao.findByInternId(internId)
        );
        log.info("Retrieved {} role history records for intern: {}", internRoleHistories.size(), internId);
        return internRoleHistories;    }

    @Override
    public InternRoleHistoryResponseDto getCurrentRoleByInternId(UUID internId) {
        log.debug("Fetching current role for intern: {}", internId);
        InternRoleHistory internRoleHistory = internRoleHistoryDao.findCurrentRoleByInternId(internId)
                .orElseThrow(() -> new EntityNotFoundException("Current role not found for intern with id", internId));
        log.info("Found current role for intern: {}, role: {}", internId, internRoleHistory.getInternRole().getName());
        return InternRoleHistoryMapper.toDto(internRoleHistory);
    }

    @Override
    public InternRoleHistoryResponseDto assignRole(InternRoleHistoryAssignRequestDto request) {
        log.debug("Assigning role to intern: {}, roleId: {}, startTime: {}",
                request.internId(), request.internRoleId(), request.startTime());

        Intern intern =internDao.findById(request.internId())
                .orElseThrow(() -> new EntityNotFoundException("Intern role not found with id ", request.internId()));

        InternRole internRole = internRoleDao.findById(request.internRoleId())
                .orElseThrow(() -> new EntityNotFoundException("Intern role not found with id ", request.internRoleId()));

        // Закрыть текущую роль если есть
        Optional<InternRoleHistory> currentRole = internRoleHistoryDao.findCurrentRoleByInternId(request.internId());
        if (currentRole.isPresent()) {
            InternRoleHistory current = currentRole.get();
            log.debug("Closing current role for intern: {}, oldRoleId: {}",
                    request.internId(), current.getInternRole().getName());
            current.setEndTime(request.startTime().minusSeconds(1));  // Закрыть перед новой ролью
            internRoleHistoryDao.update(current);
            log.info("Closed previous role for intern: {}", request.internId());
        }

        InternRoleHistory internRoleHistory = InternRoleHistoryMapper.toEntity(request);
        internRoleHistory.setIntern(intern);
        internRoleHistory.setInternRole(internRole);

        InternRoleHistory saved = internRoleHistoryDao.save(internRoleHistory);
        log.info("Role assigned successfully: internId={}, roleId={}, historyId={}",
                request.internId(), request.internRoleId(), internRoleHistory.getId());
        return InternRoleHistoryMapper.toDto(saved);
    }

    @Override
    public InternRoleHistoryResponseDto endRole(UUID id, InternRoleHistoryEndRequestDto request) {
        log.debug("Ending role for intern: {}, endTime: {}", id, request.endTime());
        InternRoleHistory internRoleHistory = internRoleHistoryDao.findCurrentRoleByInternId(id)
                .orElseThrow(() -> new EntityNotFoundException("Intern role history not found with id", id));

        // Проверка: роль уже завершена?
        if (internRoleHistory.getEndTime() != null) {
            log.warn("Attempted to end already finished role: internId={}, endTime={}", id, internRoleHistory.getEndTime());
            throw new IllegalStateException("Role is already ended at: " + internRoleHistory.getEndTime());
        }
        InternRoleHistoryMapper.endRole(internRoleHistory, request);
        InternRoleHistory updated = internRoleHistoryDao.update(internRoleHistory);
        log.info("Role ended successfully: internId={}, historyId={}, endTime={}",
                id, updated.getId(), request.endTime());
        return InternRoleHistoryMapper.toDto(updated);
    }

    @Override
    public void deleteHistory(UUID id) {
        log.debug("Deleting intern role history with id: {}", id);
        InternRoleHistory history = internRoleHistoryDao.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Intern role history not found with id ", id));

        internRoleHistoryDao.deleteById(id);
        log.info("Intern role history deleted successfully: id={}, internId={}",
                id, history.getIntern().getId());
    }
}
