package kg.nurtelecom.qa.ims.dto.response;

import java.time.LocalDateTime;

public record CandidateNumberResponseDto(
        Long id,
        Integer number,
        LocalDateTime dateTime,
        Boolean deleted,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
}