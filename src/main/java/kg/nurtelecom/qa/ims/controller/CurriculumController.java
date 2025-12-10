//package kg.nurtelecom.qa.ims.controller;
//
////import kg.nurtelecom.qa.ims.dto.CurriculumDto;
//import kg.nurtelecom.qa.ims.model.Curriculum;
//import kg.nurtelecom.qa.ims.service.CurriculumService;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.List;
//import java.util.Optional;
//
//@RestController
//@RequestMapping("/api/curriculum")
//public class CurriculumController {
//
//    private final CurriculumService curriculumService;
//
//    public CurriculumController(CurriculumService curriculumService) {
//        this.curriculumService = curriculumService;
//    }
//
//    @GetMapping
//    public ResponseEntity<List<Curriculum>> getAll(
//            @RequestParam(required = false) Long departmentId) {
//        if (departmentId != null) {
//            return ResponseEntity.ok(curriculumService.findByDepartmentId(departmentId));
//        }
//        return ResponseEntity.ok(curriculumService.findAll());
//    }
//
//    @GetMapping("/{id}")
//    public ResponseEntity<Curriculum> getById(@PathVariable Long id) {
//        Optional<Curriculum> curriculum = curriculumService.findById(id);
//        return curriculum.map(ResponseEntity::ok)
//                .orElseGet(() -> ResponseEntity.notFound().build());
//    }
//
//    @PostMapping
//    public ResponseEntity<Curriculum> create(@RequestBody CurriculumDto dto) {
//        Curriculum saved = curriculumService.create(dto);
//        return ResponseEntity.ok(saved);
//    }
//
//    @PutMapping("/{id}")
//    public ResponseEntity<Curriculum> update(@PathVariable Long id, @RequestBody CurriculumDto dto) {
//        try {
//            Curriculum updated = curriculumService.update(id, dto);
//            return ResponseEntity.ok(updated);
//        } catch (Exception e) {
//            return ResponseEntity.badRequest().build();
//        }
//    }
//
//    @DeleteMapping("/{id}")
//    public ResponseEntity<Void> delete(@PathVariable Long id) {
//        curriculumService.delete(id);
//        return ResponseEntity.noContent().build();
//    }
//}