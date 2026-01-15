package kg.nurtelecom.qa.ims.dto.response;

import java.time.LocalDateTime;
import java.util.UUID;

public record UserResponseDto(
        UUID id,
        String firstName,
        String lastName,
        String username,
        boolean active,
        LocalDateTime createdAt,
        LocalDateTime updatedAt,
        UUID roleId,
        String roleName
) {}