package kg.nurtelecom.qa.ims.dto.response;

import java.time.LocalDateTime;
import java.util.UUID;

public record AppointmentInterviewResponseDto(
        UUID id,
        Boolean deleted,
        LocalDateTime createdAt,
        LocalDateTime updatedAt,
        UUID candidateId,
        UUID numberId
) {
}