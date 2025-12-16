package kg.nurtelecom.qa.ims.service.impl;

import kg.nurtelecom.qa.ims.dto.request.LessonRequestDto;
import kg.nurtelecom.qa.ims.dto.response.LessonResponseDto;
import kg.nurtelecom.qa.ims.mapper.LessonMapper;
import kg.nurtelecom.qa.ims.model.Lesson;
import kg.nurtelecom.qa.ims.repository.LessonRepository;
import kg.nurtelecom.qa.ims.service.LessonService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class LessonServiceImpl implements LessonService {

    private final LessonRepository repository;

    public LessonServiceImpl(LessonRepository repository) {
        this.repository = repository;
    }

    @Override
    public LessonResponseDto getById(Long id) {
        Lesson lesson = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Lesson not found"));
        return LessonMapper.toDto(lesson);
    }

    @Override
    public List<LessonResponseDto> findAll() {
        return repository.findAll().stream()
                .map(LessonMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public LessonResponseDto save(LessonRequestDto dto) {
        Lesson lesson = LessonMapper.toEntity(dto);
        Lesson saved = repository.save(lesson);
        return LessonMapper.toDto(saved);
    }

    @Override
    public LessonResponseDto update(Long id, LessonRequestDto dto) {
        Lesson lesson = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Lesson not found"));
        LessonMapper.updateEntity(lesson, dto);
        Lesson updated = repository.update(id, lesson);
        return LessonMapper.toDto(updated);
    }

    @Override
    public void delete(Long id) {
        if (repository.findById(id).isEmpty()) {
            throw new RuntimeException("Lesson not found");
        }
        repository.delete(id);
    }

    @Override
    public void deleteAll() {
        repository.deleteAll();
    }
}