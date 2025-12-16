package kg.nurtelecom.qa.ims.dto.response;

import java.time.LocalDateTime;

public record InterviewResponseDto(
        Long id,
        String note,
        Boolean came,
        Integer interviewScore,
        Long candidateId,
        Long appointmentInterviewId,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
}
