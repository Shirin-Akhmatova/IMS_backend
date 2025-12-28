package kg.nurtelecom.qa.ims.service;

import kg.nurtelecom.qa.ims.dto.response.CallStatusResponseDto;

import java.util.List;

public interface CallStatusService {
    List<CallStatusResponseDto> getAll();
}
