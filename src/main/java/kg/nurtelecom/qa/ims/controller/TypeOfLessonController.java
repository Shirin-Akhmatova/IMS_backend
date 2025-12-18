package kg.nurtelecom.qa.ims.controller;

import kg.nurtelecom.qa.ims.dto.request.TypeOfLessonRequestDto;
import kg.nurtelecom.qa.ims.dto.response.TypeOfLessonResponseDto;
import kg.nurtelecom.qa.ims.service.TypeOfLessonService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/type-of-lessons")
public class TypeOfLessonController {

    private final TypeOfLessonService typeOfLessonService;

    public TypeOfLessonController(TypeOfLessonService typeOfLessonService) {
        this.typeOfLessonService = typeOfLessonService;
    }

    @GetMapping
    public ResponseEntity<List<TypeOfLessonResponseDto>> getAll() {
        return ResponseEntity.ok(typeOfLessonService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<TypeOfLessonResponseDto> getById(@PathVariable UUID id) {
        return ResponseEntity.ok(typeOfLessonService.getById(id));
    }

    @PostMapping
    public ResponseEntity<TypeOfLessonResponseDto> create(@RequestBody TypeOfLessonRequestDto request) {
        return ResponseEntity.ok(typeOfLessonService.create(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<TypeOfLessonResponseDto> update(
            @PathVariable UUID id,
            @RequestBody TypeOfLessonRequestDto request) {
        return ResponseEntity.ok(typeOfLessonService.update(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        typeOfLessonService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
