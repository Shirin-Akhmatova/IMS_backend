package kg.nurtelecom.qa.ims.controller;

import kg.nurtelecom.qa.ims.dto.CurriculumDepartmentDto;
import kg.nurtelecom.qa.ims.dto.request.CurriculumDepartmentCreateRequest;
import kg.nurtelecom.qa.ims.dto.response.CurriculumDepartmentResponse;
import kg.nurtelecom.qa.ims.service.CurriculumDepartmentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/curriculum-departments")
public class CurriculumDepartmentController {

    private final CurriculumDepartmentService curriculumDepartmentService;

    public CurriculumDepartmentController(CurriculumDepartmentService curriculumDepartmentService) {
        this.curriculumDepartmentService = curriculumDepartmentService;
    }

    @GetMapping
    public ResponseEntity<List<CurriculumDepartmentResponse>> getAll() {
        return ResponseEntity.ok(curriculumDepartmentService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<CurriculumDepartmentResponse> getById(@PathVariable Long id) {
        return ResponseEntity.ok(curriculumDepartmentService.getById(id));
    }

    @PostMapping
    public ResponseEntity<CurriculumDepartmentResponse> create(
            @RequestBody CurriculumDepartmentCreateRequest request) {
        CurriculumDepartmentDto dto = new CurriculumDepartmentDto();
        dto.setCdName(request.getCdName()); // ← cdName!
        return ResponseEntity.ok(curriculumDepartmentService.create(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<CurriculumDepartmentResponse> update(
            @PathVariable Long id,
            @RequestBody CurriculumDepartmentCreateRequest request) {
        CurriculumDepartmentDto dto = new CurriculumDepartmentDto();
        dto.setCdName(request.getCdName()); // ← cdName!
        return ResponseEntity.ok(curriculumDepartmentService.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        curriculumDepartmentService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
