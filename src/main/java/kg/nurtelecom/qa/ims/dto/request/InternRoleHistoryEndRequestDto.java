package kg.nurtelecom.qa.ims.dto.request;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;

import java.time.LocalDateTime;

public record InternRoleHistoryEndRequestDto(
        @NotNull(message = "End time is required")
        @PastOrPresent(message = "End time cannot be in the future")
        LocalDateTime endTime
) {
}
