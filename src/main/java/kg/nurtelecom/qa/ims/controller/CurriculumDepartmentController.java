package kg.nurtelecom.qa.ims.controller;

import jakarta.validation.Valid;
import kg.nurtelecom.qa.ims.dto.request.CurriculumDepartmentRequestDto;
import kg.nurtelecom.qa.ims.dto.response.ApiResponse;
import kg.nurtelecom.qa.ims.dto.response.CurriculumDepartmentResponseDto;
import kg.nurtelecom.qa.ims.service.CurriculumDepartmentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/curriculum-departments")
public class CurriculumDepartmentController {

    private final CurriculumDepartmentService curriculumDepartmentService;

    public CurriculumDepartmentController(CurriculumDepartmentService curriculumDepartmentService) {
        this.curriculumDepartmentService = curriculumDepartmentService;
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<CurriculumDepartmentResponseDto>>> getAll() {
        List<CurriculumDepartmentResponseDto> data = curriculumDepartmentService.getAll();
        return ResponseEntity.ok(new ApiResponse<>("Success", data));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<CurriculumDepartmentResponseDto>> getById(@PathVariable UUID id) {
        CurriculumDepartmentResponseDto data = curriculumDepartmentService.getById(id);
        return ResponseEntity.ok(new ApiResponse<>("Success", data));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<CurriculumDepartmentResponseDto>> create(
            @Valid @RequestBody CurriculumDepartmentRequestDto request) {
        CurriculumDepartmentResponseDto data = curriculumDepartmentService.create(request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new ApiResponse<>("Curriculum department created successfully", data));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<CurriculumDepartmentResponseDto>> update(
            @PathVariable UUID id,
            @Valid @RequestBody CurriculumDepartmentRequestDto request) {
        CurriculumDepartmentResponseDto data = curriculumDepartmentService.update(id, request);
        return ResponseEntity.ok(new ApiResponse<>("Curriculum department updated successfully", data));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable UUID id) {
        curriculumDepartmentService.delete(id);
        return ResponseEntity.ok(new ApiResponse<>("Curriculum department deleted successfully"));
    }

    @DeleteMapping
    public ResponseEntity<ApiResponse<Void>> deleteAll() {
        curriculumDepartmentService.deleteAll();
        return ResponseEntity.ok(new ApiResponse<>("All curriculum departments deleted successfully"));
    }
}
