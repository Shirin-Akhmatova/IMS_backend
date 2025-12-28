package kg.nurtelecom.qa.ims.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record TypeOfLessonRequestDto(
        @NotBlank(message = "Lesson name is required")
        @Size(min = 2, max = 50, message = "Lesson name must be between 2 and 50 characters")
        String lessonName
) {}
