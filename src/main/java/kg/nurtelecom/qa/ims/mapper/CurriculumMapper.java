package kg.nurtelecom.qa.ims.mapper;

import kg.nurtelecom.qa.ims.dto.request.CurriculumRequestDto;
import kg.nurtelecom.qa.ims.dto.response.CurriculumResponseDto;
import kg.nurtelecom.qa.ims.model.Curriculum;

import java.util.ArrayList;
import java.util.List;

public class CurriculumMapper {

    public static List<CurriculumResponseDto> toDtoList(List<Curriculum> curricula) {
        List<CurriculumResponseDto> dtoList = new ArrayList<>();

        for (Curriculum curriculum : curricula) {
            dtoList.add(toResponseDto(curriculum));
        }
        return dtoList;
    }

    public static CurriculumResponseDto toResponseDto(Curriculum curriculum) {
        return new CurriculumResponseDto(
                curriculum.getId(),
                curriculum.getDate(),
                curriculum.getNote(),
                curriculum.getCreatedAt(),
                curriculum.getUpdatedAt(),
                curriculum.getTypeOfLessonId(),
                curriculum.getDayOfTheWeekId(),
                curriculum.getDepartmentId(),
                curriculum.getLessonsTopicId(),
                curriculum.getTeacherId()
        );
    }

    public static Curriculum toEntity(CurriculumRequestDto dto) {
        Curriculum entity = new Curriculum();
        entity.setDate(dto.date());
        entity.setNote(dto.note());
        entity.setTypeOfLessonId(dto.typeOfLessonId());
        entity.setDayOfTheWeekId(dto.dayOfTheWeekId());
        entity.setDepartmentId(dto.departmentId());
        entity.setLessonsTopicId(dto.lessonsTopicId());
        entity.setTeacherId(dto.teacherId());
        entity.setDeleted(false);
        return entity;
    }

    public static Curriculum toEntity(CurriculumResponseDto dto) {
        Curriculum entity = new Curriculum();
        entity.setId(dto.id());
        entity.setDate(dto.date());
        entity.setNote(dto.note());
        entity.setCreatedAt(dto.createdAt());
        entity.setUpdatedAt(dto.updatedAt());
        entity.setTypeOfLessonId(dto.typeOfLessonId());
        entity.setDayOfTheWeekId(dto.dayOfTheWeekId());
        entity.setDepartmentId(dto.departmentId());
        entity.setLessonsTopicId(dto.lessonsTopicId());
        entity.setTeacherId(dto.teacherId());
        entity.setDeleted(false);
        return entity;
    }
}
