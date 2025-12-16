package kg.nurtelecom.qa.ims.dto;

import kg.nurtelecom.qa.ims.model.Curriculum;

import java.time.LocalDate;

public class CurriculumDto {
    private LocalDate date;
    private String note;
    private Long typeOfLessonId;
    private Long dayOfTheWeekId;
    private Long departmentId;
    private Long lessonsTopicId;
    private Long teacherId;

    public CurriculumDto() {}

    public CurriculumDto(Curriculum curriculum) {
        this.date = curriculum.getDate();
        this.note = curriculum.getNote();
        this.typeOfLessonId = curriculum.getTypeOfLessonId();
        this.dayOfTheWeekId = curriculum.getDayOfTheWeekId();
        this.departmentId = curriculum.getDepartmentId();
        this.lessonsTopicId = curriculum.getLessonsTopicId();
        this.teacherId = curriculum.getTeacherId();
    }

    public LocalDate getDate() { return date; }
    public String getNote() { return note; }
    public Long getTypeOfLessonId() { return typeOfLessonId; }
    public Long getDayOfTheWeekId() { return dayOfTheWeekId; }
    public Long getDepartmentId() { return departmentId; }
    public Long getLessonsTopicId() { return lessonsTopicId; }
    public Long getTeacherId() { return teacherId; }

    public void setDate(LocalDate date) { this.date = date; }
    public void setNote(String note) { this.note = note; }
    public void setTypeOfLessonId(Long typeOfLessonId) { this.typeOfLessonId = typeOfLessonId; }
    public void setDayOfTheWeekId(Long dayOfTheWeekId) { this.dayOfTheWeekId = dayOfTheWeekId; }
    public void setDepartmentId(Long departmentId) { this.departmentId = departmentId; }
    public void setLessonsTopicId(Long lessonsTopicId) { this.lessonsTopicId = lessonsTopicId; }
    public void setTeacherId(Long teacherId) { this.teacherId = teacherId; }

    public Curriculum toEntity() {
        Curriculum curriculum = new Curriculum();
        curriculum.setDate(this.date);
        curriculum.setNote(this.note);
        curriculum.setTypeOfLessonId(this.typeOfLessonId);
        curriculum.setDayOfTheWeekId(this.dayOfTheWeekId);
        curriculum.setDepartmentId(this.departmentId);
        curriculum.setLessonsTopicId(this.lessonsTopicId);
        curriculum.setTeacherId(this.teacherId);
        curriculum.setDeleted(false);
        return curriculum;
    }
}
