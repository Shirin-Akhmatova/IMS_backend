package kg.nurtelecom.qa.ims.service;

import kg.nurtelecom.qa.ims.dto.request.TypeOfLessonRequestDto;
import kg.nurtelecom.qa.ims.dto.response.TypeOfLessonResponseDto;

import java.util.List;
import java.util.UUID;

public interface TypeOfLessonService {
    List<TypeOfLessonResponseDto> getAll();
    TypeOfLessonResponseDto getById(UUID id);
    TypeOfLessonResponseDto create(TypeOfLessonRequestDto dto);
    TypeOfLessonResponseDto update(UUID id, TypeOfLessonRequestDto dto);
    void delete(UUID id);
}
