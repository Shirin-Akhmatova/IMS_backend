package kg.nurtelecom.qa.ims.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record DayOfTheWeekRequestDto(
        @NotBlank(message = "Day name cannot be empty")
        @Size(min = 2, max = 20, message = "Day name must be between 2 and 20 characters")
        String dayWeekName
) {}
