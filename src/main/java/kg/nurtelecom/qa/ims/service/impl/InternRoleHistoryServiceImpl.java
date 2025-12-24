package kg.nurtelecom.qa.ims.service.impl;

import kg.nurtelecom.qa.ims.dto.request.InternRoleHistoryAssignRequestDto;
import kg.nurtelecom.qa.ims.dto.request.InternRoleHistoryEndRequestDto;
import kg.nurtelecom.qa.ims.dto.response.InternRoleHistoryResponseDto;
import kg.nurtelecom.qa.ims.mapper.InternRoleHistoryMapper;
import kg.nurtelecom.qa.ims.model.InternRoleHistory;
import kg.nurtelecom.qa.ims.repository.InternRoleHistoryDao;
import kg.nurtelecom.qa.ims.service.InternRoleHistoryService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class InternRoleHistoryServiceImpl implements InternRoleHistoryService {

    private final InternRoleHistoryDao internRoleHistoryDao;

    public InternRoleHistoryServiceImpl(InternRoleHistoryDao internRoleHistoryDao) {
        this.internRoleHistoryDao = internRoleHistoryDao;
    }

    @Override
    public List<InternRoleHistoryResponseDto> getAllHistory() {
        return InternRoleHistoryMapper.toDtoList(internRoleHistoryDao.findAll());
    }

    @Override
    public InternRoleHistoryResponseDto getById(UUID id) {
        InternRoleHistory internRoleHistory = internRoleHistoryDao.findById(id)
                .orElseThrow(() -> new RuntimeException("Intern role history with id " + id + " not found"));

        return InternRoleHistoryMapper.toDto(internRoleHistory);
    }

    @Override
    public List<InternRoleHistoryResponseDto> getHistoryByInternId(UUID internId) {
        return InternRoleHistoryMapper.toDtoList(internRoleHistoryDao.findByInternId(internId));
    }

    @Override
    public InternRoleHistoryResponseDto getCurrentRoleByInternId(UUID internId) {
        InternRoleHistory internRoleHistory = internRoleHistoryDao.findCurrentRoleByInternId(internId)
                .orElseThrow(() -> new RuntimeException("Current role not found for intern with id" + internId));

        return InternRoleHistoryMapper.toDto(internRoleHistory);
    }

    @Override
    public InternRoleHistoryResponseDto assignRole(InternRoleHistoryAssignRequestDto request) {
        // Закрыть текущую роль если есть
        Optional<InternRoleHistory> currentRole =
                internRoleHistoryDao.findCurrentRoleByInternId(request.internId());
        if (currentRole.isPresent()) {
            InternRoleHistory current = currentRole.get();
            current.setEndTime(request.startTime().minusSeconds(1));  // Закрыть перед новой ролью
            internRoleHistoryDao.update(current);
        }

        InternRoleHistory internRoleHistory =  internRoleHistoryDao.save(InternRoleHistoryMapper.toEntity(request));
        return InternRoleHistoryMapper.toDto(internRoleHistory);
    }

    @Override
    public InternRoleHistoryResponseDto endRole(UUID id, InternRoleHistoryEndRequestDto request) {
        InternRoleHistory internRoleHistory = internRoleHistoryDao.findCurrentRoleByInternId(id)
                .orElseThrow(() -> new RuntimeException("Intern role history with id" + id));

        // Проверка: роль уже завершена?
        if (internRoleHistory.getEndTime() != null) {
            throw new IllegalStateException("Role is already ended at: " + internRoleHistory.getEndTime());
        }
        InternRoleHistoryMapper.endRole(internRoleHistory, request);
        InternRoleHistory updated = internRoleHistoryDao.update(internRoleHistory);

        return InternRoleHistoryMapper.toDto(updated);
    }

    @Override
    public void deleteHistory(UUID id) {
        InternRoleHistory history = internRoleHistoryDao.findById(id)
                .orElseThrow(() -> new RuntimeException("Intern role history with id " + id + " not found"));

        internRoleHistoryDao.deleteById(id);
    }
}
