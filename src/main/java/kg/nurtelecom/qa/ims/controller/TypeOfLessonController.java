package kg.nurtelecom.qa.ims.controller;

import jakarta.validation.Valid;
import kg.nurtelecom.qa.ims.dto.request.TypeOfLessonRequestDto;
import kg.nurtelecom.qa.ims.dto.response.ApiResponse;
import kg.nurtelecom.qa.ims.dto.response.TypeOfLessonResponseDto;
import kg.nurtelecom.qa.ims.service.TypeOfLessonService;
import org.springframework.http.HttpStatus;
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
    public ResponseEntity<ApiResponse<List<TypeOfLessonResponseDto>>> getAll() {
        List<TypeOfLessonResponseDto> data = typeOfLessonService.getAll();
        return ResponseEntity.ok(new ApiResponse<>("Success", data));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<TypeOfLessonResponseDto>> getById(@PathVariable UUID id) {
        TypeOfLessonResponseDto data = typeOfLessonService.getById(id);
        return ResponseEntity.ok(new ApiResponse<>("Success", data));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<TypeOfLessonResponseDto>> create(
            @Valid @RequestBody TypeOfLessonRequestDto request) {
        TypeOfLessonResponseDto data = typeOfLessonService.create(request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new ApiResponse<>("Type of lesson created successfully", data));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<TypeOfLessonResponseDto>> update(
            @PathVariable UUID id,
            @Valid @RequestBody TypeOfLessonRequestDto request) {
        TypeOfLessonResponseDto data = typeOfLessonService.update(id, request);
        return ResponseEntity.ok(new ApiResponse<>("Type of lesson updated successfully", data));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable UUID id) {
        typeOfLessonService.delete(id);
        return ResponseEntity.ok(new ApiResponse<>("Type of lesson deleted successfully"));
    }
}
