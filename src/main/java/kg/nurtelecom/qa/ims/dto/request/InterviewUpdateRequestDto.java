package kg.nurtelecom.qa.ims.dto.request;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;

public record InterviewUpdateRequestDto(
        Boolean came,
        String note,

        @Min(value = 1, message = "Score must be at least 1")
        @Max(value = 5, message = "Score must not exceed 5")
        Integer interviewScore
) {
}
