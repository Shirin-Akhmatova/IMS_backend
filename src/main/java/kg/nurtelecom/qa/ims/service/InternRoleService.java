package kg.nurtelecom.qa.ims.service;

import kg.nurtelecom.qa.ims.dto.request.InternRoleRequestDto;
import kg.nurtelecom.qa.ims.dto.response.InternRoleResponseDto;

import java.util.List;

public interface InternRoleService {

    InternRoleResponseDto createInternRole(InternRoleRequestDto dto);
    InternRoleResponseDto getById(Long id);
    List<InternRoleResponseDto> getAllInternRoles();
    InternRoleResponseDto updateInternRole(Long id, InternRoleRequestDto dto);
    void deleteInternRole(Long id);
}
