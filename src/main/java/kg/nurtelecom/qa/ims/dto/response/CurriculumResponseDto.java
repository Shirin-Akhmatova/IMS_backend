package kg.nurtelecom.qa.ims.dto.response;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class CurriculumResponseDto {
    private Long id;
    private LocalDate date;
    private String note;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private Long typeOfLessonId;
    private Long dayOfTheWeekId;
    private Long departmentId;
    private Long lessonsTopicId;
    private Long teacherId;

    public CurriculumResponseDto() {}

    public CurriculumResponseDto(kg.nurtelecom.qa.ims.model.Curriculum curriculum) {
        this.id = curriculum.getId();
        this.date = curriculum.getDate();
        this.note = curriculum.getNote();
        this.createdAt = curriculum.getCreatedAt();
        this.updatedAt = curriculum.getUpdatedAt();
        this.typeOfLessonId = curriculum.getTypeOfLessonId();
        this.dayOfTheWeekId = curriculum.getDayOfTheWeekId();
        this.departmentId = curriculum.getDepartmentId();
        this.lessonsTopicId = curriculum.getLessonsTopicId();
        this.teacherId = curriculum.getTeacherId();
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }

    public String getNote() { return note; }
    public void setNote(String note) { this.note = note; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }

    public Long getTypeOfLessonId() { return typeOfLessonId; }
    public void setTypeOfLessonId(Long typeOfLessonId) { this.typeOfLessonId = typeOfLessonId; }

    public Long getDayOfTheWeekId() { return dayOfTheWeekId; }
    public void setDayOfTheWeekId(Long dayOfTheWeekId) { this.dayOfTheWeekId = dayOfTheWeekId; }

    public Long getDepartmentId() { return departmentId; }
    public void setDepartmentId(Long departmentId) { this.departmentId = departmentId; }

    public Long getLessonsTopicId() { return lessonsTopicId; }
    public void setLessonsTopicId(Long lessonsTopicId) { this.lessonsTopicId = lessonsTopicId; }

    public Long getTeacherId() { return teacherId; }
    public void setTeacherId(Long teacherId) { this.teacherId = teacherId; }
}
