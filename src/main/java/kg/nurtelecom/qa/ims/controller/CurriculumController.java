package kg.nurtelecom.qa.ims.controller;

import jakarta.validation.Valid;
import kg.nurtelecom.qa.ims.dto.request.CurriculumRequestDto;
import kg.nurtelecom.qa.ims.dto.response.ApiResponse;
import kg.nurtelecom.qa.ims.dto.response.CurriculumResponseDto;
import kg.nurtelecom.qa.ims.service.CurriculumService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/curriculum")
public class CurriculumController {

    private final CurriculumService curriculumService;

    public CurriculumController(CurriculumService curriculumService) {
        this.curriculumService = curriculumService;
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<CurriculumResponseDto>>> getAll(
            @RequestParam(required = false) UUID departmentId) {
        List<CurriculumResponseDto> data;
        if (departmentId != null) {
            data = curriculumService.getByDepartmentId(departmentId);
        } else {
            data = curriculumService.getAll();
        }
        return ResponseEntity.ok(new ApiResponse<>("Success", data));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<CurriculumResponseDto>> getById(@PathVariable UUID id) {
        CurriculumResponseDto data = curriculumService.getById(id);
        return ResponseEntity.ok(new ApiResponse<>("Success", data));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<CurriculumResponseDto>> create(
            @Valid @RequestBody CurriculumRequestDto request) {
        CurriculumResponseDto data = curriculumService.create(request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new ApiResponse<>("Curriculum created successfully", data));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<CurriculumResponseDto>> update(
            @PathVariable UUID id,
            @Valid @RequestBody CurriculumRequestDto request) {
        CurriculumResponseDto data = curriculumService.update(id, request);
        return ResponseEntity.ok(new ApiResponse<>("Curriculum updated successfully", data));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable UUID id) {
        curriculumService.delete(id);
        return ResponseEntity.ok(new ApiResponse<>("Curriculum deleted successfully"));
    }
}
