package kg.nurtelecom.qa.ims.service;

import kg.nurtelecom.qa.ims.dto.request.DateOfTheWeekRequestDto;
import kg.nurtelecom.qa.ims.dto.response.DateOfTheWeekResponseDto;

import java.util.List;

public interface DateOfTheWeekService {

    DateOfTheWeekResponseDto getById(Long id);
    List<DateOfTheWeekResponseDto> findAll();
    DateOfTheWeekResponseDto save(DateOfTheWeekRequestDto dto);
    DateOfTheWeekResponseDto update(Long id, DateOfTheWeekRequestDto dto);
    void delete(Long id);
    void deleteAll();
}