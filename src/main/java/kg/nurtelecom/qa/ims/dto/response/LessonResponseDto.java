package kg.nurtelecom.qa.ims.dto.response;

import java.time.LocalDateTime;
import java.util.UUID;

public record LessonResponseDto(
        UUID id,
        String lessonName,
        Boolean deleted,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {}