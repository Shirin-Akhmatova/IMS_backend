package kg.nurtelecom.qa.ims.service.impl;

import kg.nurtelecom.qa.ims.repository.TypeOfLessonDao;
import kg.nurtelecom.qa.ims.dto.request.TypeOfLessonRequestDto;
import kg.nurtelecom.qa.ims.dto.response.TypeOfLessonResponseDto;
import kg.nurtelecom.qa.ims.mapper.TypeOfLessonMapper;
import kg.nurtelecom.qa.ims.model.TypeOfLesson;
import kg.nurtelecom.qa.ims.service.TypeOfLessonService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@Transactional
public class TypeOfLessonServiceImpl implements TypeOfLessonService {

    private final TypeOfLessonDao typeOfLessonDao;

    public TypeOfLessonServiceImpl(TypeOfLessonDao typeOfLessonDao) {
        this.typeOfLessonDao = typeOfLessonDao;
    }

    @Override
    public List<TypeOfLessonResponseDto> getAll() {
        return typeOfLessonDao.findAll().stream()
                .map(TypeOfLessonMapper::toResponseDto)
                .collect(Collectors.toList());
    }

    @Override
    public TypeOfLessonResponseDto getById(UUID id) {
        TypeOfLesson type = typeOfLessonDao.findById(id)
                .orElseThrow(() -> new RuntimeException("Type of lesson not found: " + id));
        return TypeOfLessonMapper.toResponseDto(type);
    }

    @Override
    public TypeOfLessonResponseDto create(TypeOfLessonRequestDto dto) {
        // ИСПРАВЛЕНО: dto.lessonName() вместо dto.getLessonName()
        if (dto.lessonName() == null || dto.lessonName().trim().isEmpty()) {
            throw new IllegalArgumentException("Lesson name is required");
        }

        TypeOfLesson entity = TypeOfLessonMapper.toEntity(dto);
        TypeOfLesson saved = typeOfLessonDao.save(entity);
        return TypeOfLessonMapper.toResponseDto(saved);
    }

    @Override
    public TypeOfLessonResponseDto update(UUID id, TypeOfLessonRequestDto dto) {
        TypeOfLesson current = typeOfLessonDao.findById(id)
                .orElseThrow(() -> new RuntimeException("Type of lesson not found: " + id));

        TypeOfLesson entity = TypeOfLessonMapper.toEntity(dto);
        entity.setId(id);
        entity.setDeleted(current.getDeleted());
        entity.setCreatedAt(current.getCreatedAt());

        typeOfLessonDao.update(id, entity);
        return getById(id);
    }

    @Override
    public void delete(UUID id) {
        typeOfLessonDao.delete(id);
    }
}
