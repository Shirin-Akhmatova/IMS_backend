package kg.nurtelecom.qa.ims.service;

import kg.nurtelecom.qa.ims.dto.request.DepartmentRequestDto;
import kg.nurtelecom.qa.ims.dto.response.DepartmentResponseDto;

import java.util.List;
import java.util.UUID;

public interface DepartmentService {

    List<DepartmentResponseDto> getAll();
    DepartmentResponseDto getById(UUID id);
    DepartmentResponseDto create(DepartmentRequestDto dto);
    DepartmentResponseDto update(UUID id, DepartmentRequestDto dto);
    void delete(UUID id);




}
