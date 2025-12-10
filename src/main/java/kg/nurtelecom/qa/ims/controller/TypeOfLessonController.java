//package kg.nurtelecom.qa.ims.controller;
//
//import kg.nurtelecom.qa.ims.dto.TypeOfLessonDto;
//import kg.nurtelecom.qa.ims.model.TypeOfLesson;
//import kg.nurtelecom.qa.ims.service.TypeOfLessonService;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.List;
//import java.util.Optional;
//
//@RestController
//@RequestMapping("/api/type-of-lessons")
//public class TypeOfLessonController {
//
//    private final TypeOfLessonService typeOfLessonService;
//
//    public TypeOfLessonController(TypeOfLessonService typeOfLessonService) {
//        this.typeOfLessonService = typeOfLessonService;
//    }
//
//    @GetMapping
//    public ResponseEntity<List<TypeOfLesson>> getAll() {
//        return ResponseEntity.ok(typeOfLessonService.findAll());
//    }
//
//    @GetMapping("/{id}")
//    public ResponseEntity<TypeOfLesson> getById(@PathVariable Long id) {
//        Optional<TypeOfLesson> type = typeOfLessonService.findById(id);
//        return type.map(ResponseEntity::ok)
//                .orElseGet(() -> ResponseEntity.notFound().build());
//    }
//
//    @PostMapping
//    public ResponseEntity<TypeOfLesson> create(@RequestBody TypeOfLessonDto dto) {
//        TypeOfLesson saved = typeOfLessonService.create(dto);
//        return ResponseEntity.ok(saved);
//    }
//
//    @PutMapping("/{id}")
//    public ResponseEntity<TypeOfLesson> update(@PathVariable Long id, @RequestBody TypeOfLessonDto dto) {
//        try {
//            TypeOfLesson updated = typeOfLessonService.update(id, dto);
//            return ResponseEntity.ok(updated);
//        } catch (Exception e) {
//            return ResponseEntity.badRequest().build();
//        }
//    }
//
//    @DeleteMapping("/{id}")
//    public ResponseEntity<Void> delete(@PathVariable Long id) {
//        typeOfLessonService.delete(id);
//        return ResponseEntity.noContent().build();
//    }
//}