package kg.nurtelecom.qa.ims.controller;

import kg.nurtelecom.qa.ims.dto.TypeOfLessonDto;
import kg.nurtelecom.qa.ims.dto.request.TypeOfLessonCreateRequest;
import kg.nurtelecom.qa.ims.dto.request.TypeOfLessonUpdateRequest;
import kg.nurtelecom.qa.ims.dto.response.TypeOfLessonResponse;
import kg.nurtelecom.qa.ims.service.TypeOfLessonService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/type-of-lessons")
public class TypeOfLessonController {

    private final TypeOfLessonService typeOfLessonService;

    public TypeOfLessonController(TypeOfLessonService typeOfLessonService) {
        this.typeOfLessonService = typeOfLessonService;
    }

    @GetMapping
    public ResponseEntity<List<TypeOfLessonResponse>> getAll() {
        return ResponseEntity.ok(typeOfLessonService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<TypeOfLessonResponse> getById(@PathVariable Long id) {
        return ResponseEntity.ok(typeOfLessonService.getById(id));
    }

    @PostMapping
    public ResponseEntity<TypeOfLessonResponse> create(@RequestBody TypeOfLessonCreateRequest request) {
        TypeOfLessonDto dto = new TypeOfLessonDto();
        dto.setLessonName(request.getLessonName());
        return ResponseEntity.ok(typeOfLessonService.create(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<TypeOfLessonResponse> update(
            @PathVariable Long id,
            @RequestBody TypeOfLessonUpdateRequest request) {
        TypeOfLessonDto dto = new TypeOfLessonDto();
        dto.setLessonName(request.getLessonName());
        return ResponseEntity.ok(typeOfLessonService.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        typeOfLessonService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
