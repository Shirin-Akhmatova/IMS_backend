package kg.nurtelecom.qa.ims.dto.response;

import kg.nurtelecom.qa.ims.model.CurriculumDepartment;
import java.time.LocalDateTime;

public class CurriculumDepartmentResponseDto {
    private Long id;
    private String cdName;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public CurriculumDepartmentResponseDto() {}

    public CurriculumDepartmentResponseDto(CurriculumDepartment dept) {
        this.id = dept.getId();
        this.cdName = dept.getCdName();
        this.createdAt = dept.getCreatedAt();
        this.updatedAt = dept.getUpdatedAt();
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getCdName() { return cdName; }
    public void setCdName(String cdName) { this.cdName = cdName; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
}
