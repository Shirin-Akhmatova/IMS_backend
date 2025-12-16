package kg.nurtelecom.qa.ims.service;

import kg.nurtelecom.qa.ims.dto.request.AppointmentInterviewRequestDto;
import kg.nurtelecom.qa.ims.dto.response.AppointmentInterviewResponseDto;

import java.util.List;

public interface AppointmentInterviewService {

    List<AppointmentInterviewResponseDto> getAll();

    AppointmentInterviewResponseDto getById(Long id);

    AppointmentInterviewResponseDto create(AppointmentInterviewRequestDto dto);

    AppointmentInterviewResponseDto update(Long id, AppointmentInterviewRequestDto dto);

    void delete(Long id);
}