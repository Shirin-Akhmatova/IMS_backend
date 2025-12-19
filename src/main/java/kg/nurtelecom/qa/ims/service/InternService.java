package kg.nurtelecom.qa.ims.service;

import kg.nurtelecom.qa.ims.dto.response.InternResponseDto;

import java.util.List;
import java.util.UUID;

public interface InternService {

    List<InternResponseDto> getAll();

    InternResponseDto getById(UUID id);

    void update(UUID internId, UUID teamId);
}

