package kg.nurtelecom.qa.ims.service;

import kg.nurtelecom.qa.ims.dto.TypeOfLessonDto;
import kg.nurtelecom.qa.ims.dto.response.TypeOfLessonResponse;

import java.util.List;

public interface TypeOfLessonService {
    List<TypeOfLessonResponse> getAll();
    TypeOfLessonResponse getById(Long id);
    TypeOfLessonResponse create(TypeOfLessonDto dto);
    TypeOfLessonResponse update(Long id, TypeOfLessonDto dto);
    void delete(Long id);
}
