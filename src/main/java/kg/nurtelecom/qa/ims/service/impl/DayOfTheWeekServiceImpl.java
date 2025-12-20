package kg.nurtelecom.qa.ims.service.impl;

import kg.nurtelecom.qa.ims.dto.request.DayOfTheWeekRequestDto;
import kg.nurtelecom.qa.ims.dto.response.DayOfTheWeekResponseDto;
import kg.nurtelecom.qa.ims.exception.EntityNotFoundException;
import kg.nurtelecom.qa.ims.mapper.DayOfTheWeekMapper;
import kg.nurtelecom.qa.ims.model.DayOfTheWeek;
import kg.nurtelecom.qa.ims.repository.DayOfTheWeekDao;
import kg.nurtelecom.qa.ims.service.DayOfTheWeekService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class DayOfTheWeekServiceImpl implements DayOfTheWeekService {

    private final DayOfTheWeekDao dayOfTheWeekDao;

    public DayOfTheWeekServiceImpl(DayOfTheWeekDao dayOfTheWeekDao) {
        this.dayOfTheWeekDao = dayOfTheWeekDao;
    }

    @Override
    public DayOfTheWeekResponseDto getDayOfTheWeekById(UUID id) {
        DayOfTheWeek entity = dayOfTheWeekDao.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Day Of The Week not found",id));
        return DayOfTheWeekMapper.toDto(entity);
    }

    @Override
    public List<DayOfTheWeekResponseDto> getAllDaysOfTheWeek() {
        return dayOfTheWeekDao.findAll().stream()
                .map(DayOfTheWeekMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public DayOfTheWeekResponseDto createDayOfTheWeek(DayOfTheWeekRequestDto dto) {
        DayOfTheWeek entity = DayOfTheWeekMapper.toEntity(dto);
        DayOfTheWeek saved = dayOfTheWeekDao.save(entity);
        return DayOfTheWeekMapper.toDto(saved);
    }

    @Override
    public DayOfTheWeekResponseDto updateDayOfTheWeek(UUID id, DayOfTheWeekRequestDto dto) {
        DayOfTheWeek entity = dayOfTheWeekDao.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Day Of The Week not found",id));
        DayOfTheWeekMapper.updateEntity(entity, dto);
        DayOfTheWeek updated = dayOfTheWeekDao.update(id, entity);
        return DayOfTheWeekMapper.toDto(updated);
    }

    @Override
    public void deleteDayOfTheWeek(UUID id) {
        if (dayOfTheWeekDao.findById(id).isEmpty()) {
            throw new RuntimeException("DayOfTheWeek not found");
        }
        dayOfTheWeekDao.delete(id);
    }

    @Override
    public void deleteAllDaysOfTheWeek() {
        dayOfTheWeekDao.deleteAll();
    }
}
