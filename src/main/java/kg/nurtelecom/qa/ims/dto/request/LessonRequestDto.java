package kg.nurtelecom.qa.ims.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record LessonRequestDto(
        @NotBlank(message = "Lesson name cannot be empty")
        @Size(min = 3, max = 300, message = "Lesson name must be between 3 and 300 characters")
        String lessonName
) {}