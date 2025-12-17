package kg.nurtelecom.qa.ims.mapper;

import kg.nurtelecom.qa.ims.dto.request.LessonRequestDto;
import kg.nurtelecom.qa.ims.dto.response.LessonResponseDto;
import kg.nurtelecom.qa.ims.model.Lesson;

import java.time.LocalDateTime;

public class LessonMapper {

    public static Lesson toEntity(LessonRequestDto dto) {
        Lesson lesson = new Lesson();
        lesson.setName(dto.lessonName());
        lesson.setDeleted(false);
        lesson.setCreatedAt(LocalDateTime.now());
        lesson.setUpdatedAt(LocalDateTime.now());
        return lesson;
    }

    public static LessonResponseDto toDto(Lesson lesson) {
        return new LessonResponseDto(
                lesson.getId(),
                lesson.getName(),
                lesson.getDeleted(),
                lesson.getCreatedAt(),
                lesson.getUpdatedAt()
        );
    }

    public static void updateEntity(Lesson lesson, LessonRequestDto dto) {
        lesson.setName(dto.lessonName());
        lesson.setUpdatedAt(LocalDateTime.now());
    }
}