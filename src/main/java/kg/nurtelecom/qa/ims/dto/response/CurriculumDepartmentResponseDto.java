package kg.nurtelecom.qa.ims.dto.response;

import java.time.LocalDateTime;
import java.util.UUID;

public record CurriculumDepartmentResponseDto(
        UUID id,
        String cdName,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
    public CurriculumDepartmentResponseDto(kg.nurtelecom.qa.ims.model.CurriculumDepartment dept) {
        this(
                dept.getId(),
                dept.getCdName(),
                dept.getCreatedAt(),
                dept.getUpdatedAt()
        );
    }
}
