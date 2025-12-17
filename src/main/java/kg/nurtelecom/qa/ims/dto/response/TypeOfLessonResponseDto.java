package kg.nurtelecom.qa.ims.dto.response;

import java.time.LocalDateTime;
import java.util.UUID;

public record TypeOfLessonResponseDto(
        UUID id,
        String lessonName,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
    public TypeOfLessonResponseDto(kg.nurtelecom.qa.ims.model.TypeOfLesson type) {
        this(
                type.getId(),
                type.getLessonName(),
                type.getCreatedAt(),
                type.getUpdatedAt()
        );
    }
}
