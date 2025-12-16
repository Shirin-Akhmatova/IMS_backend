package kg.nurtelecom.qa.ims.dto.response;

import kg.nurtelecom.qa.ims.model.TypeOfLesson;

import java.time.LocalDateTime;

public class TypeOfLessonResponse {
    private Long id;
    private String lessonName;
    private Boolean deleted;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public TypeOfLessonResponse(TypeOfLesson type) {
        this.id = type.getId();
        this.lessonName = type.getLessonName();
        this.deleted = type.getDeleted();
        this.createdAt = type.getCreatedAt();
        this.updatedAt = type.getUpdatedAt();
    }

    public Long getId() { return id; }
    public String getLessonName() { return lessonName; }
    public Boolean getDeleted() { return deleted; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public LocalDateTime getUpdatedAt() { return updatedAt; }
}
