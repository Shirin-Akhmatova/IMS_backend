package kg.nurtelecom.qa.ims.service.impl;

import kg.nurtelecom.qa.ims.dto.request.DateOfTheWeekRequestDto;
import kg.nurtelecom.qa.ims.dto.response.DateOfTheWeekResponseDto;
import kg.nurtelecom.qa.ims.mapper.DateOfTheWeekMapper;
import kg.nurtelecom.qa.ims.model.DateOfTheWeek;
import kg.nurtelecom.qa.ims.repository.DateOfTheWeekDao;
import kg.nurtelecom.qa.ims.service.DateOfTheWeekService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class DateOfTheWeekServiceImpl implements DateOfTheWeekService {

    private final DateOfTheWeekDao dateOfTheWeekDao;

    public DateOfTheWeekServiceImpl(DateOfTheWeekDao dateOfTheWeekDao) {
        this.dateOfTheWeekDao = dateOfTheWeekDao;
    }

    @Override
    public DateOfTheWeekResponseDto getById(Long id) {
        DateOfTheWeek entity = dateOfTheWeekDao.findById(id)
                .orElseThrow(() -> new RuntimeException("DateOfTheWeek not found"));
        return DateOfTheWeekMapper.toDto(entity);
    }

    @Override
    public List<DateOfTheWeekResponseDto> findAll() {
        return dateOfTheWeekDao.findAll().stream()
                .map(DateOfTheWeekMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public DateOfTheWeekResponseDto save(DateOfTheWeekRequestDto dto) {
        DateOfTheWeek entity = DateOfTheWeekMapper.toEntity(dto);
        DateOfTheWeek saved = dateOfTheWeekDao.save(entity);
        return DateOfTheWeekMapper.toDto(saved);
    }

    @Override
    public DateOfTheWeekResponseDto update(Long id, DateOfTheWeekRequestDto dto) {
        DateOfTheWeek entity = dateOfTheWeekDao.findById(id)
                .orElseThrow(() -> new RuntimeException("DateOfTheWeek not found"));
        DateOfTheWeekMapper.updateEntity(entity, dto);
        DateOfTheWeek updated = dateOfTheWeekDao.update(id, entity);
        return DateOfTheWeekMapper.toDto(updated);
    }

    @Override
    public void delete(Long id) {
        if (dateOfTheWeekDao.findById(id).isEmpty()) {
            throw new RuntimeException("DateOfTheWeek not found");
        }
        dateOfTheWeekDao.delete(id);
    }

    @Override
    public void deleteAll() {
        dateOfTheWeekDao.deleteAll();
    }
}