package kg.nurtelecom.qa.ims.service;

import kg.nurtelecom.qa.ims.dto.request.RoleRequestDto;
import kg.nurtelecom.qa.ims.dto.response.RoleResponseDto;

import java.util.List;
import java.util.UUID;

public interface RoleService {
    List<RoleResponseDto> find();
    RoleResponseDto findById(UUID id);
    RoleResponseDto save(RoleRequestDto roleDto);
    RoleResponseDto update(UUID id, RoleRequestDto roleDto);
    void delete(UUID id);
}