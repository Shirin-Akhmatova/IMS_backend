package kg.nurtelecom.qa.ims.service;

import kg.nurtelecom.qa.ims.dto.request.LessonRequestDto;
import kg.nurtelecom.qa.ims.dto.response.LessonResponseDto;

import java.util.List;
import java.util.UUID;

public interface LessonService {

    LessonResponseDto getLessonById(UUID id);
    List<LessonResponseDto> getAllLessons();
    LessonResponseDto createLesson(LessonRequestDto dto);
    LessonResponseDto updateLesson(UUID id, LessonRequestDto dto);
    void deleteLesson(UUID id);
    void deleteAllLessons();

}
