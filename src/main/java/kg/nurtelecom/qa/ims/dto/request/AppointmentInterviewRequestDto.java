package kg.nurtelecom.qa.ims.dto.request;

public record AppointmentInterviewRequestDto(
        Long candidateId,
        Long numberId,
        Boolean deleted
) {
}