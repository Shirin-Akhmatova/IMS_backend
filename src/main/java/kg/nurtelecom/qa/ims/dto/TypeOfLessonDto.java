package kg.nurtelecom.qa.ims.dto;

import kg.nurtelecom.qa.ims.model.TypeOfLesson;

public class TypeOfLessonDto {
    private Long id;
    private String lessonName;

    public TypeOfLessonDto() {}

    public TypeOfLessonDto(TypeOfLesson type) {
        this.id = type.getId();
        this.lessonName = type.getLessonName();
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getLessonName() { return lessonName; }
    public void setLessonName(String lessonName) { this.lessonName = lessonName; }

    public TypeOfLesson toEntity() {
        TypeOfLesson entity = new TypeOfLesson();
        entity.setId(this.id);
        entity.setLessonName(this.lessonName);
        entity.setDeleted(false);
        return entity;
    }
}
