package kg.nurtelecom.qa.ims.service.impl;

import kg.nurtelecom.qa.ims.dto.request.LessonRequestDto;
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
    public LessonResponseDto getLessonById(UUID id) {
        Lesson lesson = lessonDao.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Lesson not found",id));
        return LessonMapper.toDto(lesson);
    }

    @Override
    public List<LessonResponseDto> getAllLessons() {
        return lessonDao.findAll().stream()
                .map(LessonMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public LessonResponseDto createLesson(LessonRequestDto dto) {
        Lesson lesson = LessonMapper.toEntity(dto);
        Lesson savedLesson = lessonDao.save(lesson);
        return LessonMapper.toDto(savedLesson);
    }

    @Override
    public LessonResponseDto updateLesson(UUID id, LessonRequestDto dto) {
        Lesson lesson = lessonDao.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Lesson not found",id));
        LessonMapper.updateEntity(lesson, dto);
        Lesson updatedLesson = lessonDao.update(id, lesson);
        return LessonMapper.toDto(updatedLesson);
    }

    @Override
    public void deleteLesson(UUID id) {
        if (lessonDao.findById(id).isEmpty()) {
            throw new RuntimeException("Lesson not found");
        }
        lessonDao.deleteById(id);
    }

    @Override
    public void deleteAllLessons() {
        lessonDao.deleteAll();
    }
}