package kg.nurtelecom.qa.ims.dto.request;

public record InterviewUpdateRequestDto(
        Boolean came,
        String note,
        Integer interviewScore
) {
}
