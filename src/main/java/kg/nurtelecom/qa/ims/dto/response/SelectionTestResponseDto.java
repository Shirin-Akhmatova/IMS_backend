package kg.nurtelecom.qa.ims.dto.response;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

public record SelectionTestResponseDto(
        UUID id,
        LocalDateTime startTest,
        LocalDateTime endTest,
        String durationTest,
        BigDecimal scores,
        Boolean passedTest,
        Boolean deleted,
        LocalDateTime createdAt,
        LocalDateTime updatedAt,
        UUID candidateId
) {
}