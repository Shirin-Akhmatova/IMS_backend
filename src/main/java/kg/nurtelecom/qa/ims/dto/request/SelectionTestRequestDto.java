package kg.nurtelecom.qa.ims.dto.request;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

public record SelectionTestRequestDto(
        LocalDateTime startTest,
        LocalDateTime endTest,

        @Size(max = 50, message = "durationTest must be <= 50 characters")
        String durationTest,

        @DecimalMin(value = "0.0", message = "scores must be >= 0")
        @DecimalMax(value = "100.0", message = "scores must be <= 100")
        BigDecimal scores,

        Boolean passedTest,
        Boolean deleted,

        @NotNull(message = "candidateId is required")
        UUID candidateId
) {
}