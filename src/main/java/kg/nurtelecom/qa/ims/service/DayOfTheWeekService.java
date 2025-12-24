package kg.nurtelecom.qa.ims.service;

import kg.nurtelecom.qa.ims.dto.request.DayOfTheWeekRequestDto;
import kg.nurtelecom.qa.ims.dto.response.ApiResponse;
import kg.nurtelecom.qa.ims.dto.response.DayOfTheWeekResponseDto;

import java.util.List;
import java.util.UUID;

public interface DayOfTheWeekService {

    ApiResponse<DayOfTheWeekResponseDto> getDayOfTheWeekById(UUID id);

    ApiResponse<List<DayOfTheWeekResponseDto>> getAllDaysOfTheWeek();

    ApiResponse<DayOfTheWeekResponseDto> createDayOfTheWeek(DayOfTheWeekRequestDto dto);

    ApiResponse<DayOfTheWeekResponseDto> updateDayOfTheWeek(UUID id, DayOfTheWeekRequestDto dto);

    ApiResponse<Void> deleteDayOfTheWeek(UUID id);

    ApiResponse<Void> deleteAllDaysOfTheWeek();
}
