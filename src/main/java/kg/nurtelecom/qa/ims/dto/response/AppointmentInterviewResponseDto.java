package kg.nurtelecom.qa.ims.dto.response;

import java.time.LocalDateTime;

public record AppointmentInterviewResponseDto(
        Long id,
        Boolean deleted,
        LocalDateTime createdAt,
        LocalDateTime updatedAt,
        Long candidateId,
        Long numberId
) {
}