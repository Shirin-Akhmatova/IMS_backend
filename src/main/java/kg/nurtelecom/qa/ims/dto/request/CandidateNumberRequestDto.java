package kg.nurtelecom.qa.ims.dto.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;

public record CandidateNumberRequestDto(
        @NotNull(message = "number is required")
        @Min(value = 1, message = "number must be >= 1")
        Integer number,

        @NotNull(message = "dateTime is required")
        LocalDateTime dateTime,

        Boolean deleted
) {
}