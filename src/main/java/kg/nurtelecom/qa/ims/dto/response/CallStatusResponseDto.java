package kg.nurtelecom.qa.ims.dto.response;

import java.time.LocalDateTime;
import java.util.UUID;

public record CallStatusResponseDto(
        UUID id,
        String name,
        LocalDateTime created_at,
        LocalDateTime updated_at
) {
}
