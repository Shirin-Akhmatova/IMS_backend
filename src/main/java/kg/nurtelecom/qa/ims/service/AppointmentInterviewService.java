package kg.nurtelecom.qa.ims.service;

import kg.nurtelecom.qa.ims.dto.request.AppointmentInterviewRequestDto;
import kg.nurtelecom.qa.ims.dto.response.AppointmentInterviewResponseDto;

import java.util.List;
import java.util.UUID;

public interface AppointmentInterviewService {

    List<AppointmentInterviewResponseDto> getAll();

    AppointmentInterviewResponseDto getById(UUID id);

    AppointmentInterviewResponseDto create(AppointmentInterviewRequestDto dto);

    AppointmentInterviewResponseDto update(UUID id, AppointmentInterviewRequestDto dto);

    void delete(UUID id);
}