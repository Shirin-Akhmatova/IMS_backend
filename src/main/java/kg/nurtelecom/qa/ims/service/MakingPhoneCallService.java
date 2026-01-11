package kg.nurtelecom.qa.ims.service;

import kg.nurtelecom.qa.ims.dto.request.MakingPhoneCallRequestDto;
import kg.nurtelecom.qa.ims.dto.response.MakingPhoneCallResponseDto;

import java.util.List;
import java.util.UUID;

public interface MakingPhoneCallService {
    List<MakingPhoneCallResponseDto> getAll();

    MakingPhoneCallResponseDto getById(UUID id);

    MakingPhoneCallResponseDto create(MakingPhoneCallRequestDto mPCRDto);

    MakingPhoneCallResponseDto update(UUID id, MakingPhoneCallRequestDto dto);

    void deleteById(UUID id);

    void deleteAll();
}
