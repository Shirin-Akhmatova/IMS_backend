package kg.nurtelecom.qa.ims.dto.response;

import java.time.LocalDateTime;

public record InternRoleResponseDto (
        Long id,
        String name,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
}
