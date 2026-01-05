package kg.nurtelecom.qa.ims.dto.response;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

public record InternResponseDto(
        UUID id,
        boolean excluded,
        boolean blackList,
        BigDecimal currentScore,
        LocalDateTime createdAt,
        LocalDateTime updatedAt,
        UUID candidateId,
        UUID currentTeamId,
        UUID roleInTeamId,
        UUID departmentId
) {}
