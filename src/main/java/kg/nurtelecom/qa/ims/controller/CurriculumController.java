package kg.nurtelecom.qa.ims.controller;

import kg.nurtelecom.qa.ims.dto.request.CurriculumRequestDto;
import kg.nurtelecom.qa.ims.dto.response.CurriculumResponseDto;
import kg.nurtelecom.qa.ims.service.CurriculumService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/curriculum")
public class CurriculumController {

    private final CurriculumService curriculumService;

    public CurriculumController(CurriculumService curriculumService) {
        this.curriculumService = curriculumService;
    }

    @GetMapping
    public ResponseEntity<List<CurriculumResponseDto>> getAll(
            @RequestParam(required = false) Long departmentId) {
        if (departmentId != null) {
            return ResponseEntity.ok(curriculumService.getByDepartmentId(departmentId));
        }
        return ResponseEntity.ok(curriculumService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<CurriculumResponseDto> getById(@PathVariable Long id) {
        return ResponseEntity.ok(curriculumService.getById(id));
    }

    @PostMapping
    public ResponseEntity<CurriculumResponseDto> create(@RequestBody CurriculumRequestDto request) {
        return ResponseEntity.ok(curriculumService.create(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<CurriculumResponseDto> update(
            @PathVariable Long id,
            @RequestBody CurriculumRequestDto request) {
        return ResponseEntity.ok(curriculumService.update(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        curriculumService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
