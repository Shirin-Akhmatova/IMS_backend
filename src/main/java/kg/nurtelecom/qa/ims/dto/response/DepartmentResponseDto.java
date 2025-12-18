package kg.nurtelecom.qa.ims.dto.response;

import java.time.LocalDateTime;
import java.util.UUID;

public record DepartmentResponseDto (
        UUID id,
        String departmentTitle,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
){}
