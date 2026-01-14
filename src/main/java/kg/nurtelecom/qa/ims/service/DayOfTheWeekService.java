package kg.nurtelecom.qa.ims.service;

import kg.nurtelecom.qa.ims.dto.request.DayOfTheWeekRequestDto;
import kg.nurtelecom.qa.ims.dto.response.DayOfTheWeekResponseDto;
import java.util.List;
import java.util.UUID;

public interface DayOfTheWeekService {
    List<DayOfTheWeekResponseDto> getAll();
    DayOfTheWeekResponseDto getById(UUID id);
    DayOfTheWeekResponseDto create(DayOfTheWeekRequestDto dto);
    DayOfTheWeekResponseDto update(UUID id, DayOfTheWeekRequestDto dto);
    void delete(UUID id);
    void deleteAll();
}