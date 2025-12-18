package kg.nurtelecom.qa.ims.service;

import kg.nurtelecom.qa.ims.dto.request.InterviewCreateRequestDto;
import kg.nurtelecom.qa.ims.dto.request.InterviewUpdateRequestDto;
import kg.nurtelecom.qa.ims.dto.response.InterviewResponseDto;

import java.util.List;
import java.util.UUID;

public interface InterviewService {

    List<InterviewResponseDto> getAll();
    InterviewResponseDto getById(UUID id);
    List<InterviewResponseDto> getByCandidateId(UUID candidateId);
    List<InterviewResponseDto> getByAppointmentInterviewId(UUID appointmentInterviewId);
    InterviewResponseDto create(InterviewCreateRequestDto dto);
    InterviewResponseDto update(UUID id, InterviewUpdateRequestDto dto);
    void delete(UUID id);
}
