package kg.nurtelecom.qa.ims.service.impl;

import kg.nurtelecom.qa.ims.dto.request.DayOfTheWeekRequestDto;
import kg.nurtelecom.qa.ims.dto.response.DayOfTheWeekResponseDto;
import kg.nurtelecom.qa.ims.exception.EntityNotFoundException;
import kg.nurtelecom.qa.ims.mapper.DayOfTheWeekMapper;
import kg.nurtelecom.qa.ims.model.DayOfTheWeek;
import kg.nurtelecom.qa.ims.repository.DayOfTheWeekDao;
import kg.nurtelecom.qa.ims.service.DayOfTheWeekService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.UUID;

@Service
public class DayOfTheWeekServiceImpl implements DayOfTheWeekService {
    private static final Logger log = LoggerFactory.getLogger(DayOfTheWeekServiceImpl.class);
    private final DayOfTheWeekDao dayOfTheWeekDao;

    public DayOfTheWeekServiceImpl(DayOfTheWeekDao dayOfTheWeekDao) {
        this.dayOfTheWeekDao = dayOfTheWeekDao;
    }

    @Override
    public List<DayOfTheWeekResponseDto> getAll() {
        log.debug("Fetching all days of the week");
        List<DayOfTheWeekResponseDto> days = DayOfTheWeekMapper.toDtoList(dayOfTheWeekDao.findAll());
        log.info("Retrieved {} days", days.size());
        return days;
    }

    @Override
    public DayOfTheWeekResponseDto getById(UUID id) {
        log.debug("Fetching day by id: {}", id);
        DayOfTheWeek entity = dayOfTheWeekDao.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Day Of The Week not found with id: ", id));
        log.info("Found day: {}", entity.getDayWeekName());
        return DayOfTheWeekMapper.toDto(entity);
    }

    @Override
    public DayOfTheWeekResponseDto create(DayOfTheWeekRequestDto dto) {
        log.debug("Creating new day: {}", dto.dayWeekName());
        DayOfTheWeek entity = dayOfTheWeekDao.save(DayOfTheWeekMapper.toEntity(dto));
        log.info("Day created successfully with id: {}", entity.getId());
        return DayOfTheWeekMapper.toDto(entity);
    }

    @Override
    public DayOfTheWeekResponseDto update(UUID id, DayOfTheWeekRequestDto dto) {
        log.debug("Updating day with id: {}", id);
        DayOfTheWeek entity = dayOfTheWeekDao.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Day Of The Week not found with id: ", id));
        DayOfTheWeekMapper.updateEntityFromRequest(entity, dto);
        DayOfTheWeek updated = dayOfTheWeekDao.update(id, entity);
        log.info("Day updated successfully: id={}, new name={}", id, dto.dayWeekName());
        return DayOfTheWeekMapper.toDto(updated);
    }

    @Override
    public void delete(UUID id) {
        log.debug("Deleting day with id: {}", id);
        DayOfTheWeek entity = dayOfTheWeekDao.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Day Of The Week not found with id: ", id));
        dayOfTheWeekDao.delete(id);
        log.info("Day deleted successfully: id={}, name={}", id, entity.getDayWeekName());
    }

    @Override
    public void deleteAll() {
        log.warn("Requesting to delete all days of the week from database");
        dayOfTheWeekDao.deleteAll();
        log.info("All days deleted successfully");
    }
}