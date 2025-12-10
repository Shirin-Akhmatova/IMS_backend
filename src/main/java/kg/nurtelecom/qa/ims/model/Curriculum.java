package kg.nurtelecom.qa.ims.model;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class Curriculum {
    private Long id;
    private LocalDate date;
    private String note;
    private Boolean deleted;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    private Long typeOfLessonId;
    private Long dayOfTheWeekId;
    private Long departmentId;
    private Long lessonsTopicId;
    private Long teacherId;

    public Curriculum() {}

    public Curriculum(Long id, LocalDate date, String note, Boolean deleted,
                      LocalDateTime createdAt, LocalDateTime updatedAt,
                      Long typeOfLessonId, Long dayOfTheWeekId, Long departmentId,
                      Long lessonsTopicId, Long teacherId) {
        this.id = id;
        this.date = date;
        this.note = note;
        this.deleted = deleted;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.typeOfLessonId = typeOfLessonId;
        this.dayOfTheWeekId = dayOfTheWeekId;
        this.departmentId = departmentId;
        this.lessonsTopicId = lessonsTopicId;
        this.teacherId = teacherId;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }

    public String getNote() { return note; }
    public void setNote(String note) { this.note = note; }

    public Boolean getDeleted() { return deleted; }
    public void setDeleted(Boolean deleted) { this.deleted = deleted; }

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