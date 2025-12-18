package kg.nurtelecom.qa.ims.dto.request;

import java.util.UUID;

public record AppointmentInterviewRequestDto(
        UUID candidateId,
        UUID numberId,
        Boolean deleted
) {
}