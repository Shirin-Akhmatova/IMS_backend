package kg.nurtelecom.qa.ims.service;

import kg.nurtelecom.qa.ims.model.TypeOfLesson;
import kg.nurtelecom.qa.ims.repository.TypeOfLessonRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

//@Service
//@Transactional
//public class TypeOfLessonService {
//
//    private final TypeOfLessonRepository typeOfLessonRepository;
//
//    public TypeOfLessonService(TypeOfLessonRepository typeOfLessonRepository) {
//        this.typeOfLessonRepository = typeOfLessonRepository;
//    }
//
//    public List<TypeOfLesson> findAll() {
//        return typeOfLessonRepository.findAll();
//    }
//
//    public Optional<TypeOfLesson> findById(Long id) {
//        return typeOfLessonRepository.findById(id);
//    }
//
//    public TypeOfLesson create(TypeOfLessonDto dto) {
//        if (dto.getLessonName() == null || dto.getLessonName().trim().isEmpty()) {
//            throw new IllegalArgumentException("Название типа занятия обязательно");
//        }
//        return typeOfLessonRepository.insert(dto.toEntity());
//    }
//
//    public TypeOfLesson update(Long id, TypeOfLessonDto dto) {
//        return typeOfLessonRepository.update(id, dto.toEntity());
//    }
//
//    public void delete(Long id) {
//        typeOfLessonRepository.softDelete(id);
//    }
//}