package kg.nurtelecom.qa.ims.controller;

import jakarta.validation.Valid;
import kg.nurtelecom.qa.ims.dto.request.LessonRequestDto;
import kg.nurtelecom.qa.ims.dto.response.LessonResponseDto;
import kg.nurtelecom.qa.ims.service.LessonService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/lesson")
public class LessonController {

    private final LessonService lessonService;

    public LessonController(LessonService lessonService) {
        this.lessonService = lessonService;
    }

    @GetMapping
    public List<LessonResponseDto> getAll() {
        return lessonService.getAllLessons();
    }

    @GetMapping("/{id}")
    public LessonResponseDto get(@PathVariable UUID id) {
        return lessonService.getLessonById(id);
    }

    @PostMapping
    public LessonResponseDto create(@Valid @RequestBody LessonRequestDto dto) {
        return lessonService.createLesson(dto);
    }

    @PutMapping("/{id}")
    public LessonResponseDto update(@PathVariable UUID id, @RequestBody LessonRequestDto dto) {
        return lessonService.updateLesson(id, dto);
    }

    @DeleteMapping
    public void deleteAll() {
        lessonService.deleteAllLessons();
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable UUID id) {
        lessonService.deleteLesson(id);
    }
}