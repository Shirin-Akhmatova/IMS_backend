package kg.nurtelecom.qa.ims.mapper;

import kg.nurtelecom.qa.ims.dto.request.DayOfTheWeekRequestDto;
import kg.nurtelecom.qa.ims.dto.response.DayOfTheWeekResponseDto;
import kg.nurtelecom.qa.ims.model.DayOfTheWeek;

import java.time.LocalDateTime;

public class DayOfTheWeekMapper {

    public static DayOfTheWeek toEntity(DayOfTheWeekRequestDto dto) {
        DayOfTheWeek entity = new DayOfTheWeek();
        entity.setDayWeekName(dto.dayWeekName());
        entity.setDeleted(false);
        entity.setCreatedAt(LocalDateTime.now());
        entity.setUpdatedAt(LocalDateTime.now());
        return entity;
    }

    public static DayOfTheWeekResponseDto toDto(DayOfTheWeek entity) {
        return new DayOfTheWeekResponseDto(
                entity.getId(),
                entity.getDayWeekName(),
                entity.getDeleted(),
                entity.getCreatedAt(),
                entity.getUpdatedAt()
        );
    }

    public static void updateEntity(DayOfTheWeek entity, DayOfTheWeekRequestDto dto) {
        entity.setDayWeekName(dto.dayWeekName());
        entity.setUpdatedAt(LocalDateTime.now());
    }
}
