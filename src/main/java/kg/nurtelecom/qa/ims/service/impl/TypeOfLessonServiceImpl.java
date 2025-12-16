package kg.nurtelecom.qa.ims.service.impl;

import kg.nurtelecom.qa.ims.dto.TypeOfLessonDto;
import kg.nurtelecom.qa.ims.dto.response.TypeOfLessonResponse;
import kg.nurtelecom.qa.ims.model.TypeOfLesson;
import kg.nurtelecom.qa.ims.repository.TypeOfLessonRepository;
import kg.nurtelecom.qa.ims.service.TypeOfLessonService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class TypeOfLessonServiceImpl implements TypeOfLessonService {

    private final TypeOfLessonRepository typeOfLessonRepository;

    public TypeOfLessonServiceImpl(TypeOfLessonRepository typeOfLessonRepository) {
        this.typeOfLessonRepository = typeOfLessonRepository;
    }

    @Override
    public List<TypeOfLessonResponse> getAll() {
        return typeOfLessonRepository.findAll().stream()
                .map(TypeOfLessonResponse::new)
                .collect(Collectors.toList());
    }

    @Override
    public TypeOfLessonResponse getById(Long id) {
        return typeOfLessonRepository.findById(id)
                .map(TypeOfLessonResponse::new)
                .orElseThrow(() -> new RuntimeException("TypeOfLesson not found: " + id));
    }

    @Override
    public TypeOfLessonResponse create(TypeOfLessonDto dto) {
        if (dto.getLessonName() == null || dto.getLessonName().isBlank()) {
            throw new IllegalArgumentException("Lesson name is required");
        }
        TypeOfLesson entity = dto.toEntity();
        TypeOfLesson saved = typeOfLessonRepository.insert(entity);
        return new TypeOfLessonResponse(saved);
    }

    @Override
    public TypeOfLessonResponse update(Long id, TypeOfLessonDto dto) {
        TypeOfLesson current = typeOfLessonRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("TypeOfLesson not found: " + id));

        TypeOfLesson entity = dto.toEntity();
        entity.setId(id);
        entity.setDeleted(current.getDeleted());

        TypeOfLesson updated = typeOfLessonRepository.update(id, entity);
        return new TypeOfLessonResponse(updated);
    }

    @Override
    public void delete(Long id) {
        typeOfLessonRepository.softDelete(id);
    }
}
