package kg.nurtelecom.qa.ims.dto.request;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;

import java.time.LocalDateTime;
import java.util.UUID;

public record InternRoleHistoryAssignRequestDto (
        @NotNull(message = "Intern ID is required")
        UUID internId,

        @NotNull(message = "Intern Role ID is required")
        UUID internRoleId,

        @NotNull(message = "Start time is required")
        @PastOrPresent(message = "Start time cannot be in the future")
        LocalDateTime startTime
){
}
