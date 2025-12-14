package kg.nurtelecom.qa.ims.dto.request;

public record InterviewCreateRequestDto (
        Long appointmentInterviewId,
        Boolean came,
        String note,
        Integer interviewScore
){
}
