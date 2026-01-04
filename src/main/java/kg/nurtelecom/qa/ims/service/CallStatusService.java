package kg.nurtelecom.qa.ims.service;

import kg.nurtelecom.qa.ims.dto.response.CallStatusResponseDto;

import java.util.List;
import java.util.UUID;

public interface CallStatusService {
    List<CallStatusResponseDto> getAll();

    CallStatusResponseDto getById(UUID id);
}
