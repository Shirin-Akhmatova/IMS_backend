package kg.nurtelecom.qa.ims.mapper;

import kg.nurtelecom.qa.ims.dto.request.TypeOfLessonRequestDto;
import kg.nurtelecom.qa.ims.dto.response.TypeOfLessonResponseDto;
import kg.nurtelecom.qa.ims.model.TypeOfLesson;

public class TypeOfLessonMapper {

    public static TypeOfLesson toEntity(TypeOfLessonRequestDto dto) {
        TypeOfLesson entity = new TypeOfLesson();
        entity.setLessonName(dto.getLessonName());
        entity.setDeleted(false);
        return entity;
    }

    public static TypeOfLessonResponseDto toResponseDto(TypeOfLesson entity) {
        if (entity == null) return null;

        TypeOfLessonResponseDto dto = new TypeOfLessonResponseDto();
        dto.setId(entity.getId());
        dto.setLessonName(entity.getLessonName());
        dto.setCreatedAt(entity.getCreatedAt());
        dto.setUpdatedAt(entity.getUpdatedAt());
        return dto;
    }
}
