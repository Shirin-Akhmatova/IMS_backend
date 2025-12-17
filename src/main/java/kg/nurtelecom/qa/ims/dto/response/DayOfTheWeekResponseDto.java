package kg.nurtelecom.qa.ims.dto.response;

import java.time.LocalDateTime;
import java.util.UUID;

public record DayOfTheWeekResponseDto(
        UUID id,
        String dayWeekName,
        Boolean deleted,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {}
