package kg.nurtelecom.qa.ims.mapper;

import kg.nurtelecom.qa.ims.dto.request.DayOfTheWeekRequestDto;
import kg.nurtelecom.qa.ims.dto.response.DayOfTheWeekResponseDto;
import kg.nurtelecom.qa.ims.model.DayOfTheWeek;
import java.util.ArrayList;
import java.util.List;

public class DayOfTheWeekMapper {
    public static DayOfTheWeek toEntity(DayOfTheWeekRequestDto request) {
        DayOfTheWeek entity = new DayOfTheWeek();
        entity.setDayWeekName(request.dayWeekName());
        entity.setDeleted(false);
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
    public static List<DayOfTheWeekResponseDto> toDtoList(List<DayOfTheWeek> entities) {
        List<DayOfTheWeekResponseDto> dtoList = new ArrayList<>();
        if (entities != null) {
            for (DayOfTheWeek entity : entities) {
                dtoList.add(toDto(entity));
            }
        }
        return dtoList;
    }
    public static void updateEntityFromRequest(DayOfTheWeek entity, DayOfTheWeekRequestDto dto) {
        if (dto.dayWeekName() != null) {
            entity.setDayWeekName(dto.dayWeekName());
        }
    }
}