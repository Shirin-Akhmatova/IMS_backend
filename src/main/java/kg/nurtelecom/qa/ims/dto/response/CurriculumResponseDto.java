package kg.nurtelecom.qa.ims.dto.response;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

public record CurriculumResponseDto(
        UUID id,
        LocalDate date,
        String note,
        LocalDateTime createdAt,
        LocalDateTime updatedAt,
        UUID typeOfLessonId,
        UUID dayOfTheWeekId,
        UUID departmentId,
        UUID lessonsTopicId,
        UUID teacherId
) {
    public CurriculumResponseDto(kg.nurtelecom.qa.ims.model.Curriculum curriculum) {
        this(
                curriculum.getId(),
                curriculum.getDate(),
                curriculum.getNote(),
                curriculum.getCreatedAt(),
                curriculum.getUpdatedAt(),
                curriculum.getTypeOfLessonId(),
                curriculum.getDayOfTheWeekId(),
                curriculum.getDepartmentId(),
                curriculum.getLessonsTopicId(),
                curriculum.getTeacherId()
        );
    }
}
