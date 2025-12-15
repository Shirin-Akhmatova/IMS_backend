package kg.nurtelecom.qa.ims.mapper;

import kg.nurtelecom.qa.ims.dto.request.CurriculumRequestDto;
import kg.nurtelecom.qa.ims.dto.response.CurriculumResponseDto;
import kg.nurtelecom.qa.ims.model.Curriculum;

public class CurriculumMapper {

    public static Curriculum toEntity(CurriculumRequestDto dto) {
        Curriculum entity = new Curriculum();
        entity.setDate(dto.getDate());
        entity.setNote(dto.getNote());
        entity.setTypeOfLessonId(dto.getTypeOfLessonId());
        entity.setDayOfTheWeekId(dto.getDayOfTheWeekId()); // Исправлено: getDayOfTheWeekId()
        entity.setDepartmentId(dto.getDepartmentId());
        entity.setLessonsTopicId(dto.getLessonsTopicId());
        entity.setTeacherId(dto.getTeacherId());
        entity.setDeleted(false);
        return entity;
    }

    public static CurriculumResponseDto toResponseDto(Curriculum entity) {
        if (entity == null) return null;

        CurriculumResponseDto dto = new CurriculumResponseDto();
        dto.setId(entity.getId());
        dto.setDate(entity.getDate());
        dto.setNote(entity.getNote());
        dto.setCreatedAt(entity.getCreatedAt());
        dto.setUpdatedAt(entity.getUpdatedAt());
        dto.setTypeOfLessonId(entity.getTypeOfLessonId());
        dto.setDayOfTheWeekId(entity.getDayOfTheWeekId()); // Исправлено: setDayOfTheWeekId()
        dto.setDepartmentId(entity.getDepartmentId());
        dto.setLessonsTopicId(entity.getLessonsTopicId());
        dto.setTeacherId(entity.getTeacherId());
        return dto;
    }
}
