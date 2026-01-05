package kg.nurtelecom.qa.ims.dto.response;

import com.fasterxml.jackson.annotation.JsonFormat;

import java.time.LocalDateTime;
import java.util.UUID;

public record LessonResponseDto(
        UUID id,
        String lessonName,
        Boolean deleted,
        @JsonFormat(pattern = "yyyy-MM-dd")
        LocalDateTime createdAt,
        @JsonFormat(pattern = "yyyy-MM-dd")
        LocalDateTime updatedAt
) {}