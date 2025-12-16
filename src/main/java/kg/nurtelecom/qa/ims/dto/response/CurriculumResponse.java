package kg.nurtelecom.qa.ims.dto.response;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class CurriculumResponse {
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

    public CurriculumResponse(kg.nurtelecom.qa.ims.model.Curriculum curriculum) {
        this.id = curriculum.getId();
        this.date = curriculum.getDate();
        this.note = curriculum.getNote();
        this.deleted = curriculum.getDeleted();
        this.createdAt = curriculum.getCreatedAt();
        this.updatedAt = curriculum.getUpdatedAt();
        this.typeOfLessonId = curriculum.getTypeOfLessonId();
        this.dayOfTheWeekId = curriculum.getDayOfTheWeekId();
        this.departmentId = curriculum.getDepartmentId();
        this.lessonsTopicId = curriculum.getLessonsTopicId();
        this.teacherId = curriculum.getTeacherId();
    }

    public Long getId() { return id; }
    public LocalDate getDate() { return date; }
    public String getNote() { return note; }
    public Boolean getDeleted() { return deleted; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public Long getTypeOfLessonId() { return typeOfLessonId; }
    public Long getDayOfTheWeekId() { return dayOfTheWeekId; }
    public Long getDepartmentId() { return departmentId; }
    public Long getLessonsTopicId() { return lessonsTopicId; }
    public Long getTeacherId() { return teacherId; }
}