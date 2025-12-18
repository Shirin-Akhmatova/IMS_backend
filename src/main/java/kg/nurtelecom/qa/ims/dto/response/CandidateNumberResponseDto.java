package kg.nurtelecom.qa.ims.dto.response;

import java.time.LocalDateTime;
import java.util.UUID;

public record CandidateNumberResponseDto(
        UUID id,
        Integer number,
        LocalDateTime dateTime,
        Boolean deleted,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
}