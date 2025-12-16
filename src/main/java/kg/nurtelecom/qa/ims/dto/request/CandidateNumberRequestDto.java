package kg.nurtelecom.qa.ims.dto.request;

import java.time.LocalDateTime;

public record CandidateNumberRequestDto(
        Integer number,
        LocalDateTime dateTime,
        Boolean deleted
) {
}