package kg.nurtelecom.qa.ims.dto.request;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

public record SelectionTestRequestDto(
        LocalDateTime startTest,
        LocalDateTime endTest,
        String durationTest,
        BigDecimal scores,
        Boolean passedTest,
        Boolean deleted,
        UUID candidateId
) {
}