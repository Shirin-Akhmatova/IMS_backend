package kg.nurtelecom.qa.ims.dto.response;

import java.time.LocalDateTime;
import java.util.UUID;

public record RoleResponseDto(
        UUID id,
        String roleName,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {}