package kg.nurtelecom.qa.ims.dto.request;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;
import java.util.UUID;

public record CurriculumRequestDto(
        @NotNull(message = "Date is required")
        LocalDate date,

        @Size(max = 500, message = "Note cannot exceed 500 characters")
        String note,

        @NotNull(message = "Type of lesson ID is required")
        UUID typeOfLessonId,

        @NotNull(message = "Day of the week ID is required")
        UUID dayOfTheWeekId,

        @NotNull(message = "Department ID is required")
        UUID departmentId,

        @NotNull(message = "Lessons topic ID is required")
        UUID lessonsTopicId,

        @NotNull(message = "Teacher ID is required")
        UUID teacherId
) {}
