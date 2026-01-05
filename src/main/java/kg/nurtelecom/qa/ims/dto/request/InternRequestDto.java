package kg.nurtelecom.qa.ims.dto.request;

import java.math.BigDecimal;
import java.util.UUID;

public record InternRequestDto(
        Boolean excluded,
        BigDecimal currentScore,
        Boolean blackList,
        UUID candidateId,
        UUID currentTeamId,
        UUID roleInTeamId,
        UUID departmentId
) {}

