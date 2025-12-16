package kg.nurtelecom.qa.ims.service;

import kg.nurtelecom.qa.ims.dto.request.LessonRequestDto;
import kg.nurtelecom.qa.ims.dto.response.LessonResponseDto;

import java.util.List;

public interface LessonService {

    LessonResponseDto getById(Long id);
    List<LessonResponseDto> findAll();
    LessonResponseDto save(LessonRequestDto dto);
    LessonResponseDto update(Long id, LessonRequestDto dto);
    void delete(Long id);
    void deleteAll();

}
