package kg.nurtelecom.qa.ims.model;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

public class Curriculum {
    private UUID id;
    private LocalDate date;
    private String note;
    private Boolean deleted;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private UUID typeOfLessonId;
    private UUID dayOfTheWeekId;
    private UUID departmentId;
    private UUID lessonsTopicId;
    private UUID teacherId;

    public Curriculum() {}

    public Curriculum(UUID id, LocalDate date, String note, Boolean deleted,
                      LocalDateTime createdAt, LocalDateTime updatedAt,
                      UUID typeOfLessonId, UUID dayOfTheWeekId, UUID departmentId,
                      UUID lessonsTopicId, UUID teacherId) {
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

    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }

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

    public UUID getTypeOfLessonId() { return typeOfLessonId; }
    public void setTypeOfLessonId(UUID typeOfLessonId) { this.typeOfLessonId = typeOfLessonId; }

    public UUID getDayOfTheWeekId() { return dayOfTheWeekId; }
    public void setDayOfTheWeekId(UUID dayOfTheWeekId) { this.dayOfTheWeekId = dayOfTheWeekId; }

    public UUID getDepartmentId() { return departmentId; }
    public void setDepartmentId(UUID departmentId) { this.departmentId = departmentId; }

    public UUID getLessonsTopicId() { return lessonsTopicId; }
    public void setLessonsTopicId(UUID lessonsTopicId) { this.lessonsTopicId = lessonsTopicId; }

    public UUID getTeacherId() { return teacherId; }
    public void setTeacherId(UUID teacherId) { this.teacherId = teacherId; }
}
