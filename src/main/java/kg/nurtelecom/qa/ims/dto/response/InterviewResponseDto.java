package kg.nurtelecom.qa.ims.dto.response;

import kg.nurtelecom.qa.ims.model.AppointmentInterview;
import kg.nurtelecom.qa.ims.model.Candidate;

import java.time.LocalDateTime;
import java.util.UUID;

public record InterviewResponseDto(
        UUID id,
        String note,
        Boolean came,
        Integer interviewScore,
        CandidateResponseDto candidate,
        AppointmentInterviewResponseDto appointmentInterview,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
}
