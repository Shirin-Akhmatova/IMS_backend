package kg.nurtelecom.qa.ims.controller;

import kg.nurtelecom.qa.ims.dto.CurriculumDto;
import kg.nurtelecom.qa.ims.dto.request.CurriculumCreateRequest;
import kg.nurtelecom.qa.ims.dto.request.CurriculumUpdateRequest;
import kg.nurtelecom.qa.ims.dto.response.CurriculumResponse;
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
    public ResponseEntity<List<CurriculumResponse>> getAll(
            @RequestParam(required = false) Long departmentId) {
        if (departmentId != null) {
            return ResponseEntity.ok(curriculumService.getByDepartmentId(departmentId));
        }
        return ResponseEntity.ok(curriculumService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<CurriculumResponse> getById(@PathVariable Long id) {
        return ResponseEntity.ok(curriculumService.getById(id));
    }

    @PostMapping
    public ResponseEntity<CurriculumResponse> create(@RequestBody CurriculumCreateRequest request) {
        if (request.getDate() == null) {
            throw new IllegalArgumentException("Date is required");
        }

        CurriculumDto dto = toDto(request);
        return ResponseEntity.ok(curriculumService.create(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<CurriculumResponse> update(
            @PathVariable Long id,
            @RequestBody CurriculumUpdateRequest request) {

        CurriculumDto dto = toDto(request);
        return ResponseEntity.ok(curriculumService.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        curriculumService.delete(id);
        return ResponseEntity.noContent().build();
    }

    private CurriculumDto toDto(CurriculumCreateRequest request) {
        CurriculumDto dto = new CurriculumDto();
        dto.setDate(request.getDate());
        dto.setNote(request.getNote());
        dto.setTypeOfLessonId(request.getTypeOfLessonId());
        dto.setDayOfTheWeekId(request.getDayOfTheWeekId());
        dto.setDepartmentId(request.getDepartmentId());
        dto.setLessonsTopicId(request.getLessonsTopicId());
        dto.setTeacherId(request.getTeacherId());
        return dto;
    }

    private CurriculumDto toDto(CurriculumUpdateRequest request) {
        CurriculumDto dto = new CurriculumDto();
        dto.setDate(request.getDate());
        dto.setNote(request.getNote());
        dto.setTypeOfLessonId(request.getTypeOfLessonId());
        dto.setDayOfTheWeekId(request.getDayOfTheWeekId());
        dto.setDepartmentId(request.getDepartmentId());
        dto.setLessonsTopicId(request.getLessonsTopicId());
        dto.setTeacherId(request.getTeacherId());
        return dto;
    }
}
