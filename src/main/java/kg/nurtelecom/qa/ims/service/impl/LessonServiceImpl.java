package kg.nurtelecom.qa.ims.service.impl;

import kg.nurtelecom.qa.ims.dto.request.LessonRequestDto;
import kg.nurtelecom.qa.ims.dto.response.LessonResponseDto;
import kg.nurtelecom.qa.ims.exception.EntityNotFoundException;
import kg.nurtelecom.qa.ims.mapper.LessonMapper;
import kg.nurtelecom.qa.ims.model.Lesson;
import kg.nurtelecom.qa.ims.repository.LessonDao;
import kg.nurtelecom.qa.ims.service.LessonService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class LessonServiceImpl implements LessonService {

    private static final Logger log = LoggerFactory.getLogger(LessonServiceImpl.class);
    private final LessonDao lessonDao;

    public LessonServiceImpl(LessonDao lessonDao) {
        this.lessonDao = lessonDao;
    }

    @Override
    public List<LessonResponseDto> getAll() {
        log.debug("Fetching all lessons");
        List<LessonResponseDto> lessons = LessonMapper.toDtoList(lessonDao.findAll());
        log.info("Retrieved {} lessons", lessons.size());
        return lessons;
    }

    @Override
    public LessonResponseDto getById(UUID id) {
        log.debug("Fetching lesson by id: {}", id);
        Lesson lesson = lessonDao.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Lesson not found with id: ", id));
        log.info("Found lesson: {}", lesson.getName());
        return LessonMapper.toDto(lesson);
    }

    @Override
    public LessonResponseDto create(LessonRequestDto dto) {
        log.debug("Creating new lesson with title: {}", dto.lessonName());
        Lesson lesson = lessonDao.save(LessonMapper.toEntity(dto));
        log.info("Lesson created successfully with id: {}", lesson.getId());
        return LessonMapper.toDto(lesson);
    }

    @Override
    public LessonResponseDto update(UUID id, LessonRequestDto dto) {
        log.debug("Updating lesson with id: {}", id);
        Lesson lesson = lessonDao.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Lesson not found with id: ", id));

        LessonMapper.updateEntityFromRequest(lesson, dto);
        Lesson updatedLesson = lessonDao.update(id, lesson);
        log.info("Lesson updated successfully: id={}, new title={}", id, dto.lessonName());
        return LessonMapper.toDto(updatedLesson);
    }

    @Override
    public void delete(UUID id) {
        log.debug("Deleting lesson with id: {}", id);
        Lesson lesson = lessonDao.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Lesson not found with id: ", id));

        lessonDao.deleteById(id);
        log.info("Lesson deleted successfully: id={}, title={}", id, lesson.getName());
    }

    @Override
    public void deleteAll() {
        log.warn("Requesting to delete all lessons from database");
        lessonDao.deleteAll();
        log.info("All lessons deleted successfully");
    }
}