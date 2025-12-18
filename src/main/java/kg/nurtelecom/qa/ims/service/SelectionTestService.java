package kg.nurtelecom.qa.ims.service;

import kg.nurtelecom.qa.ims.dto.request.SelectionTestRequestDto;
import kg.nurtelecom.qa.ims.dto.response.SelectionTestResponseDto;

import java.util.List;
import java.util.UUID;

public interface SelectionTestService {

    List<SelectionTestResponseDto> getAll();

    SelectionTestResponseDto getById(UUID id);

    SelectionTestResponseDto create(SelectionTestRequestDto dto);

    SelectionTestResponseDto update(UUID id, SelectionTestRequestDto dto);

    void delete(UUID id);
}