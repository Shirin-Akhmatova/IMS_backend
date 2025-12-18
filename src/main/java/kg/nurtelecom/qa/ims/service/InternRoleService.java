package kg.nurtelecom.qa.ims.service;

import kg.nurtelecom.qa.ims.dto.request.InternRoleRequestDto;
import kg.nurtelecom.qa.ims.dto.response.InternRoleResponseDto;

import java.util.List;
import java.util.UUID;

public interface InternRoleService {

    List<InternRoleResponseDto> getAll();
    InternRoleResponseDto getById(UUID id);
    InternRoleResponseDto create(InternRoleRequestDto dto);
    InternRoleResponseDto update(UUID id, InternRoleRequestDto dto);
    void delete(UUID id);
}
