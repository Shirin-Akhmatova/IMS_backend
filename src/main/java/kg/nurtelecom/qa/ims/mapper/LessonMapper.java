package kg.nurtelecom.qa.ims.mapper;

import kg.nurtelecom.qa.ims.dto.request.LessonRequestDto;
import kg.nurtelecom.qa.ims.dto.response.LessonResponseDto;
import kg.nurtelecom.qa.ims.model.Lesson;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class LessonMapper {

    public static Lesson toEntity(LessonRequestDto dto) {
        Lesson lesson = new Lesson();
        lesson.setName(dto.lessonName());
        lesson.setDeleted(false);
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

    public static List<LessonResponseDto> toDtoList(List<Lesson> lessons) {
        List<LessonResponseDto> dtoList = new ArrayList<>();
        if (lessons != null) {
            for (Lesson lesson : lessons) {
                dtoList.add(toDto(lesson));
            }
        }
        return dtoList;
    }

    public static void updateEntityFromRequest(Lesson lesson, LessonRequestDto dto) {
        lesson.setName(dto.lessonName());
        lesson.setUpdatedAt(LocalDateTime.now());
    }
}