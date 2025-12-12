package kg.nurtelecom.qa.ims.dto.response;

import java.time.LocalDateTime;

public record DepartmentResponseDto (
        Long id,
        String departmentTitle,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
){}
