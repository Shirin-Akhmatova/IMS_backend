package kg.nurtelecom.qa.ims.controller;

import jakarta.validation.Valid;
import kg.nurtelecom.qa.ims.dto.request.LessonRequestDto;
import kg.nurtelecom.qa.ims.dto.response.ApiResponse;
import kg.nurtelecom.qa.ims.dto.response.LessonResponseDto;
import kg.nurtelecom.qa.ims.service.LessonService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/lesson")
public class LessonController {

    private static final Logger log = LoggerFactory.getLogger(LessonController.class);
    private final LessonService lessonService;

    public LessonController(LessonService lessonService) {
        this.lessonService = lessonService;
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<LessonResponseDto>>> getAll() {
        log.info("GET /api/lesson - Fetching all lessons");
        return ResponseEntity.status(HttpStatus.OK)
                .body(new ApiResponse<>("Lessons retrieved successfully", lessonService.getAll()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<LessonResponseDto>> getById(@PathVariable UUID id) {
        log.info("GET /api/lesson/{} - Fetching lesson by id", id);
        return ResponseEntity.status(HttpStatus.OK)
                .body(new ApiResponse<>("Lesson found", lessonService.getById(id)));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<LessonResponseDto>> create(@Valid @RequestBody LessonRequestDto dto) {
        log.info("POST /api/lesson - Creating new lesson: {}", dto.lessonName());
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new ApiResponse<>("Lesson created successfully", lessonService.create(dto)));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<LessonResponseDto>> update(@PathVariable UUID id, @RequestBody LessonRequestDto dto) {
        log.info("PUT /api/lesson/{} - Updating lesson", id);
        return ResponseEntity.status(HttpStatus.OK)
                .body(new ApiResponse<>("Lesson updated successfully", lessonService.update(id, dto)));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable UUID id) {
        log.info("DELETE /api/lesson/{} - Deleting lesson", id);
        lessonService.delete(id);
        return ResponseEntity.status(HttpStatus.OK)
                .body(new ApiResponse<>("Lesson deleted successfully"));
    }

    @DeleteMapping
    public ResponseEntity<ApiResponse<Void>> deleteAll() {
        log.warn("DELETE /api/lesson - Deleting all lessons");
        lessonService.deleteAll();
        return ResponseEntity.status(HttpStatus.OK)
                .body(new ApiResponse<>("All lessons deleted successfully"));
    }
}