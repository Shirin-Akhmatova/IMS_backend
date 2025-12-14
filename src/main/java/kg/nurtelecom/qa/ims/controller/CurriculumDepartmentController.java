package kg.nurtelecom.qa.ims.controller;

import kg.nurtelecom.qa.ims.dto.request.CurriculumDepartmentRequestDto;
import kg.nurtelecom.qa.ims.dto.response.CurriculumDepartmentResponseDto;
import kg.nurtelecom.qa.ims.service.CurriculumDepartmentService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/curriculum-departments")
public class CurriculumDepartmentController {

    private final CurriculumDepartmentService curriculumDepartmentService;

    public CurriculumDepartmentController(CurriculumDepartmentService curriculumDepartmentService) {
        this.curriculumDepartmentService = curriculumDepartmentService;
    }

    @PostMapping
    public CurriculumDepartmentResponseDto create(@RequestBody CurriculumDepartmentRequestDto dto) {
        return curriculumDepartmentService.save(dto);
    }

    @GetMapping("/{id}")
    public CurriculumDepartmentResponseDto get(@PathVariable Long id) {
        return curriculumDepartmentService.getById(id);
    }

    @GetMapping
    public List<CurriculumDepartmentResponseDto> getAll() {
        return curriculumDepartmentService.findAll();
    }

    @PutMapping("/{id}")
    public CurriculumDepartmentResponseDto update(@PathVariable Long id, @RequestBody CurriculumDepartmentRequestDto dto) {
        return curriculumDepartmentService.update(id, dto);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        curriculumDepartmentService.delete(id);
    }

    @DeleteMapping
    public void deleteAll() {
        curriculumDepartmentService.deleteAll();
    }
}