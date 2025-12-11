package kg.nurtelecom.qa.ims.dto.response;

import kg.nurtelecom.qa.ims.model.CurriculumDepartment;

import java.time.LocalDateTime;

public class CurriculumDepartmentResponse {
    private Long id;
    private String cdName;
    private Boolean deleted;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public CurriculumDepartmentResponse(CurriculumDepartment dept) {
        this.id = dept.getId();
        this.cdName = dept.getCdName();
        this.deleted = dept.getDeleted();
        this.createdAt = dept.getCreatedAt();
        this.updatedAt = dept.getUpdatedAt();
    }

    public Long getId() { return id; }
    public String getName() { return cdName; }
    public Boolean getDeleted() { return deleted; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public LocalDateTime getUpdatedAt() { return updatedAt; }
}
