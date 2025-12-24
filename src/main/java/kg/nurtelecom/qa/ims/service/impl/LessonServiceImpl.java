package kg.nurtelecom.qa.ims.service.impl;

import kg.nurtelecom.qa.ims.dto.request.LessonRequestDto;
import kg.nurtelecom.qa.ims.dto.response.ApiResponse;
import kg.nurtelecom.qa.ims.dto.response.LessonResponseDto;
import kg.nurtelecom.qa.ims.exception.EntityNotFoundException;
import kg.nurtelecom.qa.ims.mapper.LessonMapper;
import kg.nurtelecom.qa.ims.model.Lesson;
import kg.nurtelecom.qa.ims.repository.LessonDao;
import kg.nurtelecom.qa.ims.service.LessonService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class LessonServiceImpl implements LessonService {

    private final LessonDao lessonDao;

    public LessonServiceImpl(LessonDao lessonDao) {
        this.lessonDao = lessonDao;
    }

    @Override
    public ApiResponse<LessonResponseDto> getLessonById(UUID id) {
        Lesson lesson = lessonDao.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Lesson not found",id));
        return new ApiResponse<>("Lesson retrieved successfully", LessonMapper.toDto(lesson));
    }

    @Override
    public ApiResponse<List<LessonResponseDto>> getAllLessons() {
        List<LessonResponseDto> lessons = lessonDao.findAll().stream()
                .map(LessonMapper::toDto)
                .collect(Collectors.toList());
        return new ApiResponse<>("All lessons retrieved successfully", lessons);
    }

    @Override
    public ApiResponse<LessonResponseDto> createLesson(LessonRequestDto dto) {
        Lesson lesson = LessonMapper.toEntity(dto);
        Lesson savedLesson = lessonDao.save(lesson);
        return new ApiResponse<>("Lesson created successfully", LessonMapper.toDto(savedLesson));
    }

    @Override
    public ApiResponse<LessonResponseDto> updateLesson(UUID id, LessonRequestDto dto) {
        Lesson lesson = lessonDao.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Lesson not found",id));
        LessonMapper.updateEntity(lesson, dto);
        Lesson updatedLesson = lessonDao.update(id, lesson);
        return new ApiResponse<>("Lesson updated successfully", LessonMapper.toDto(updatedLesson));
    }

    @Override
    public ApiResponse<Void> deleteLesson(UUID id) {
        if (lessonDao.findById(id).isEmpty()) {
            throw new RuntimeException("Lesson not found");
        }
        lessonDao.deleteById(id);
        return new ApiResponse<>("Lesson deleted successfully", null);
    }

    @Override
    public ApiResponse<Void> deleteAllLessons() {
        lessonDao.deleteAll();
        return new ApiResponse<>("All lessons deleted successfully", null);
    }
}