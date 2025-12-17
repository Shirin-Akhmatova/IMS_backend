package kg.nurtelecom.qa.ims.dto.response;

import java.time.LocalDateTime;
import java.util.UUID;

public record TopicResponseDto(
        UUID id,
        String topicName,
        Boolean deleted,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {}
