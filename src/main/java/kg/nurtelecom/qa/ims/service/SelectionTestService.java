package kg.nurtelecom.qa.ims.service;

import kg.nurtelecom.qa.ims.dto.request.SelectionTestRequestDto;
import kg.nurtelecom.qa.ims.dto.response.SelectionTestResponseDto;

import java.util.List;

public interface SelectionTestService {

    List<SelectionTestResponseDto> getAll();

    SelectionTestResponseDto getById(Long id);

    SelectionTestResponseDto create(SelectionTestRequestDto dto);

    SelectionTestResponseDto update(Long id, SelectionTestRequestDto dto);

    void delete(Long id);
}