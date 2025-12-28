package kg.nurtelecom.qa.ims.service;

import kg.nurtelecom.qa.ims.dto.request.LessonRequestDto;
import kg.nurtelecom.qa.ims.dto.response.ApiResponse;
import kg.nurtelecom.qa.ims.dto.response.LessonResponseDto;

import java.util.List;
import java.util.UUID;

public interface LessonService {

    ApiResponse<LessonResponseDto> getLessonById(UUID id);
    ApiResponse<List<LessonResponseDto>> getAllLessons();
    ApiResponse<LessonResponseDto> createLesson(LessonRequestDto dto);
    ApiResponse<LessonResponseDto> updateLesson(UUID id, LessonRequestDto dto);
    ApiResponse<Void> deleteLesson(UUID id);
    ApiResponse<Void> deleteAllLessons();

}
