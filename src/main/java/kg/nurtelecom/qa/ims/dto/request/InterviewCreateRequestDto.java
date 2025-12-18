package kg.nurtelecom.qa.ims.dto.request;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

import java.util.UUID;

public record InterviewCreateRequestDto (
        @NotNull(message = "Appointment Interview ID is required")
        Long appointmentInterviewId,

        @NotNull(message = "Came status is required")
        Boolean came,

        String note,

        @Min(value = 1, message = "Score must be at least 1")
        @Max(value = 5, message = "Score must not exceed 5")
        Integer interviewScore
){
}
