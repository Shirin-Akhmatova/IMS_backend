package kg.nurtelecom.qa.ims.mapper;

import kg.nurtelecom.qa.ims.dto.request.TypeOfLessonRequestDto;
import kg.nurtelecom.qa.ims.dto.response.TypeOfLessonResponseDto;
import kg.nurtelecom.qa.ims.model.TypeOfLesson;

import java.util.ArrayList;
import java.util.List;

public class TypeOfLessonMapper {

    public static List<TypeOfLessonResponseDto> toDtoList(List<TypeOfLesson> types) {
        List<TypeOfLessonResponseDto> dtoList = new ArrayList<>();

        for (TypeOfLesson type : types) {
            dtoList.add(toResponseDto(type));
        }
        return dtoList;
    }

    public static TypeOfLessonResponseDto toResponseDto(TypeOfLesson type) {
        return new TypeOfLessonResponseDto(
                type.getId(),
                type.getLessonName(),
                type.getCreatedAt(),
                type.getUpdatedAt()
        );
    }

    public static TypeOfLesson toEntity(TypeOfLessonRequestDto dto) {
        TypeOfLesson entity = new TypeOfLesson();
        entity.setLessonName(dto.lessonName());
        entity.setDeleted(false);
        return entity;
    }

    public static TypeOfLesson toEntity(TypeOfLessonResponseDto dto) {
        TypeOfLesson entity = new TypeOfLesson();
        entity.setId(dto.id());
        entity.setLessonName(dto.lessonName());
        entity.setCreatedAt(dto.createdAt());
        entity.setUpdatedAt(dto.updatedAt());
        entity.setDeleted(false);
        return entity;
    }
}
