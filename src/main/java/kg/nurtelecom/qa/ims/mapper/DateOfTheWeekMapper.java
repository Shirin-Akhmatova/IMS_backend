package kg.nurtelecom.qa.ims.mapper;

import kg.nurtelecom.qa.ims.dto.request.DateOfTheWeekRequestDto;
import kg.nurtelecom.qa.ims.dto.response.DateOfTheWeekResponseDto;
import kg.nurtelecom.qa.ims.model.DateOfTheWeek;

import java.time.LocalDateTime;

public class DateOfTheWeekMapper {

    public static DateOfTheWeek toEntity(DateOfTheWeekRequestDto dto) {
        DateOfTheWeek entity = new DateOfTheWeek();
        entity.setName(dto.getName());
        entity.setDeleted(false);
        entity.setCreatedAt(LocalDateTime.now());
        entity.setUpdatedAt(LocalDateTime.now());
        return entity;
    }

    public static DateOfTheWeekResponseDto toDto(DateOfTheWeek entity) {
        DateOfTheWeekResponseDto dto = new DateOfTheWeekResponseDto();
        dto.setId(entity.getId());
        dto.setName(entity.getName());
        dto.setDeleted(entity.getDeleted());
        dto.setCreatedAt(entity.getCreatedAt());
        dto.setUpdatedAt(entity.getUpdatedAt());
        return dto;
    }

    public static void updateEntity(DateOfTheWeek entity, DateOfTheWeekRequestDto dto) {
        entity.setName(dto.getName());
        entity.setUpdatedAt(LocalDateTime.now());
    }
}