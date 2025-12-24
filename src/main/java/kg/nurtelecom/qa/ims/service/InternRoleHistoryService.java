package kg.nurtelecom.qa.ims.service;

import kg.nurtelecom.qa.ims.dto.request.InternRoleHistoryAssignRequestDto;
import kg.nurtelecom.qa.ims.dto.request.InternRoleHistoryEndRequestDto;
import kg.nurtelecom.qa.ims.dto.response.InternRoleHistoryResponseDto;

import java.util.List;
import java.util.UUID;

public interface InternRoleHistoryService {

    List<InternRoleHistoryResponseDto> getAllHistory();
    InternRoleHistoryResponseDto getById(UUID id);
    List<InternRoleHistoryResponseDto> getHistoryByInternId(UUID internId);
    InternRoleHistoryResponseDto getCurrentRoleByInternId(UUID internId);
    InternRoleHistoryResponseDto assignRole(InternRoleHistoryAssignRequestDto request);
    InternRoleHistoryResponseDto endRole(UUID id, InternRoleHistoryEndRequestDto request);
    void deleteHistory(UUID id);

}
