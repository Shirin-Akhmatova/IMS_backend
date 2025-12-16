package kg.nurtelecom.qa.ims.service;

import kg.nurtelecom.qa.ims.dto.request.TypeOfLessonRequestDto;
import kg.nurtelecom.qa.ims.dto.response.TypeOfLessonResponseDto;
import java.util.List;

public interface TypeOfLessonService {
    List<TypeOfLessonResponseDto> getAll();
    TypeOfLessonResponseDto getById(Long id);
    TypeOfLessonResponseDto create(TypeOfLessonRequestDto dto);
    TypeOfLessonResponseDto update(Long id, TypeOfLessonRequestDto dto);
    void delete(Long id);
}
