package kg.nurtelecom.qa.ims.dto.request;

import java.time.LocalDate;
import java.util.UUID;

public record CurriculumRequestDto(
        LocalDate date,
        String note,
        UUID typeOfLessonId,
        UUID dayOfTheWeekId,
        UUID departmentId,
        UUID lessonsTopicId,
        UUID teacherId
) {}
