package kg.nurtelecom.qa.ims.controller;

import kg.nurtelecom.qa.ims.dto.request.LessonRequestDto;
import kg.nurtelecom.qa.ims.dto.response.LessonResponseDto;
import kg.nurtelecom.qa.ims.service.LessonService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/lessons")
public class LessonController {

    private final LessonService lessonService;

    public LessonController(LessonService lessonService) {
        this.lessonService = lessonService;
    }

    @PostMapping
    public LessonResponseDto create(@RequestBody LessonRequestDto dto) {
        return lessonService.save(dto);
    }

    @GetMapping("/{id}")
    public LessonResponseDto get(@PathVariable Long id) {
        return lessonService.getById(id);
    }

    @GetMapping
    public List<LessonResponseDto> getAll() {
        return lessonService.findAll();
    }

    @PutMapping("/{id}")
    public LessonResponseDto update(@PathVariable Long id, @RequestBody LessonRequestDto dto) {
        return lessonService.update(id, dto);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        lessonService.delete(id);
    }

    @DeleteMapping
    public void deleteAll() {
        lessonService.deleteAll();
    }
}
