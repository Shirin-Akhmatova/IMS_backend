package kg.nurtelecom.qa.ims.service;

import kg.nurtelecom.qa.ims.dto.request.DayOfTheWeekRequestDto;
import kg.nurtelecom.qa.ims.dto.response.DayOfTheWeekResponseDto;

import java.util.List;
import java.util.UUID;

public interface DayOfTheWeekService {

    DayOfTheWeekResponseDto getDayOfTheWeekById(UUID id);

    List<DayOfTheWeekResponseDto> getAllDaysOfTheWeek();

    DayOfTheWeekResponseDto createDayOfTheWeek(DayOfTheWeekRequestDto dto);

    DayOfTheWeekResponseDto updateDayOfTheWeek(UUID id, DayOfTheWeekRequestDto dto);

    void deleteDayOfTheWeek(UUID id);

    void deleteAllDaysOfTheWeek();
}
