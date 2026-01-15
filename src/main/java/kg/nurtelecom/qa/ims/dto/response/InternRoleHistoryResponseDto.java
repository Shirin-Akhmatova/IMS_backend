package kg.nurtelecom.qa.ims.dto.response;

import java.time.LocalDateTime;
import java.util.UUID;

public record InternRoleHistoryResponseDto(
        UUID id,
        LocalDateTime startTime,
        LocalDateTime endTime,
        LocalDateTime createdAt,
        LocalDateTime updatedAt,
        boolean isCurrent,
        InternResponseDto intern,
        InternRoleResponseDto internRole
) {
}
