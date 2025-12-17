package kg.nurtelecom.qa.ims.controller;

import kg.nurtelecom.qa.ims.dto.request.CurriculumDepartmentRequestDto;
import kg.nurtelecom.qa.ims.dto.response.CurriculumDepartmentResponseDto;
import kg.nurtelecom.qa.ims.service.CurriculumDepartmentService;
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
    public ResponseEntity<List<CurriculumDepartmentResponseDto>> getAll() {
        return ResponseEntity.ok(curriculumDepartmentService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<CurriculumDepartmentResponseDto> getById(@PathVariable UUID id) {
        return ResponseEntity.ok(curriculumDepartmentService.getById(id));
    }

    @PostMapping
    public ResponseEntity<CurriculumDepartmentResponseDto> create(@RequestBody CurriculumDepartmentRequestDto request) {
        return ResponseEntity.ok(curriculumDepartmentService.create(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<CurriculumDepartmentResponseDto> update(
            @PathVariable UUID id,
            @RequestBody CurriculumDepartmentRequestDto request) {
        return ResponseEntity.ok(curriculumDepartmentService.update(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        curriculumDepartmentService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping
    public ResponseEntity<Void> deleteAll() {
        curriculumDepartmentService.deleteAll();
        return ResponseEntity.noContent().build();
    }
}
