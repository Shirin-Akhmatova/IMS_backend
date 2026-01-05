package kg.nurtelecom.qa.ims.service.impl;

import kg.nurtelecom.qa.ims.dto.request.DayOfTheWeekRequestDto;
import kg.nurtelecom.qa.ims.dto.response.ApiResponse;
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
    public ApiResponse<DayOfTheWeekResponseDto> getDayOfTheWeekById(UUID id) {
        DayOfTheWeek entity = dayOfTheWeekDao.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Day Of The Week not found", id));
        return new ApiResponse<>("Day retrieved successfully", DayOfTheWeekMapper.toDto(entity));
    }

    @Override
    public ApiResponse<List<DayOfTheWeekResponseDto>> getAllDaysOfTheWeek() {
        List<DayOfTheWeekResponseDto> days = dayOfTheWeekDao.findAll().stream()
                .map(DayOfTheWeekMapper::toDto)
                .collect(Collectors.toList());
        return new ApiResponse<>("All days retrieved successfully", days);
    }

    @Override
    public ApiResponse<DayOfTheWeekResponseDto> createDayOfTheWeek(DayOfTheWeekRequestDto dto) {
        DayOfTheWeek entity = DayOfTheWeekMapper.toEntity(dto);
        DayOfTheWeek saved = dayOfTheWeekDao.save(entity);
        return new ApiResponse<>("Day created successfully", DayOfTheWeekMapper.toDto(saved));
    }

    @Override
    public ApiResponse<DayOfTheWeekResponseDto> updateDayOfTheWeek(UUID id, DayOfTheWeekRequestDto dto) {
        DayOfTheWeek entity = dayOfTheWeekDao.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Day Of The Week not found", id));
        DayOfTheWeekMapper.updateEntity(entity, dto);
        DayOfTheWeek updated = dayOfTheWeekDao.update(id, entity);
        return new ApiResponse<>("Day updated successfully", DayOfTheWeekMapper.toDto(updated));
    }

    @Override
    public ApiResponse<Void> deleteDayOfTheWeek(UUID id) {
        if (dayOfTheWeekDao.findById(id).isEmpty()) {
            throw new RuntimeException("DayOfTheWeek not found");
        }
        dayOfTheWeekDao.delete(id);
        return new ApiResponse<>("Day deleted successfully", null);
    }

    @Override
    public ApiResponse<Void> deleteAllDaysOfTheWeek() {
        dayOfTheWeekDao.deleteAll();
        return new ApiResponse<>("All days deleted successfully", null);
    }
}
