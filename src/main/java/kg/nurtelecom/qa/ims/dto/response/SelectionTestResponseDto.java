package kg.nurtelecom.qa.ims.dto.response;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record SelectionTestResponseDto(
        Long id,
        LocalDateTime startTest,
        LocalDateTime endTest,
        String durationTest,
        BigDecimal scores,
        Boolean passedTest,
        Boolean deleted,
        LocalDateTime createdAt,
        LocalDateTime updatedAt,
        Long candidateId
) {
}