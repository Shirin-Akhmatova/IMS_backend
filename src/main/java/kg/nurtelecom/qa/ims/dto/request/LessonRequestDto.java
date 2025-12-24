package kg.nurtelecom.qa.ims.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record LessonRequestDto(
        @NotBlank(message = "Lesson name cannot be empty")
        @Size(min = 2, max = 100, message = "Lesson name must be between 2 and 100 characters")
        String lessonName
) {}