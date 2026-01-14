package kg.nurtelecom.qa.ims.service;

import kg.nurtelecom.qa.ims.dto.request.LessonRequestDto;
import kg.nurtelecom.qa.ims.dto.response.LessonResponseDto;

import java.util.List;
import java.util.UUID;

public interface LessonService {
    List<LessonResponseDto> getAll();
    LessonResponseDto getById(UUID id);
    LessonResponseDto create(LessonRequestDto dto);
    LessonResponseDto update(UUID id, LessonRequestDto dto);
    void delete(UUID id);
    void deleteAll();
}