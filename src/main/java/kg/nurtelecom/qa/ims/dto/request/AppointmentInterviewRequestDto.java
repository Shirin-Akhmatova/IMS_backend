package kg.nurtelecom.qa.ims.dto.request;

import jakarta.validation.constraints.NotNull;

import java.util.UUID;

public record AppointmentInterviewRequestDto(
        @NotNull(message = "candidateId is required")
        UUID candidateId,

        @NotNull(message = "numberId is required")
        UUID numberId,
        Boolean deleted
) {
}