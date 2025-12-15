package kg.nurtelecom.qa.ims.dto.response;

import java.time.LocalDateTime;

public class TypeOfLessonResponseDto {
    private Long id;
    private String lessonName;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public TypeOfLessonResponseDto() {}

    public TypeOfLessonResponseDto(kg.nurtelecom.qa.ims.model.TypeOfLesson type) {
        this.id = type.getId();
        this.lessonName = type.getLessonName();
        this.createdAt = type.getCreatedAt();
        this.updatedAt = type.getUpdatedAt();
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getLessonName() { return lessonName; }
    public void setLessonName(String lessonName) { this.lessonName = lessonName; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
}
