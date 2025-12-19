package kg.nurtelecom.qa.ims.service;

import kg.nurtelecom.qa.ims.dto.request.InternTeamRequestDto;
import kg.nurtelecom.qa.ims.dto.response.InternTeamResponseDto;

import java.util.List;
import java.util.UUID;

public interface InternTeamService {

    List<InternTeamResponseDto> get();

    InternTeamResponseDto getById(UUID id);

    InternTeamResponseDto create(InternTeamRequestDto dto);

    InternTeamResponseDto update(UUID id, InternTeamRequestDto dto);

    void delete(UUID id);
}

