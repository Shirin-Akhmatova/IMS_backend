package kg.nurtelecom.qa.ims.mapper;

import kg.nurtelecom.qa.ims.dto.request.LessonRequestDto;
import kg.nurtelecom.qa.ims.dto.response.LessonResponseDto;
import kg.nurtelecom.qa.ims.model.Lesson;

import java.time.LocalDateTime;

public class LessonMapper {

    public static Lesson toEntity(LessonRequestDto dto) {
        Lesson lesson = new Lesson();
        lesson.setName(dto.getName());
        lesson.setDeleted(false);
        lesson.setCreatedAt(LocalDateTime.now());
        lesson.setUpdatedAt(LocalDateTime.now());
        return lesson;
    }

    public static LessonResponseDto toDto(Lesson lesson) {
        LessonResponseDto dto = new LessonResponseDto();
        dto.setId(lesson.getId());
        dto.setName(lesson.getName());
        dto.setDeleted(lesson.getDeleted());
        dto.setCreatedAt(lesson.getCreatedAt());
        dto.setUpdatedAt(lesson.getUpdatedAt());
        return dto;
    }

    public static void updateEntity(Lesson lesson, LessonRequestDto dto) {
        lesson.setName(dto.getName());
        lesson.setUpdatedAt(LocalDateTime.now());
    }
}
