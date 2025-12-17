package kg.nurtelecom.qa.ims.service;

import kg.nurtelecom.qa.ims.dto.request.InterviewCreateRequestDto;
import kg.nurtelecom.qa.ims.dto.request.InterviewUpdateRequestDto;
import kg.nurtelecom.qa.ims.dto.response.InterviewResponseDto;

import java.util.List;

public interface InterviewService {
    InterviewResponseDto createInterview(InterviewCreateRequestDto dto);
    InterviewResponseDto getById(Long id);
    List<InterviewResponseDto> getByCandidateId(Long candidateId);
    List<InterviewResponseDto> getByAppointmentInterviewId(Long appointmentInterviewId);
    List<InterviewResponseDto> getAllInterviews();
    InterviewResponseDto updateInterview(Long id, InterviewUpdateRequestDto dto);
    void deleteInterview(Long id);
}
