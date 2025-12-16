package kg.nurtelecom.qa.ims.model;

import java.time.LocalDateTime;

public class CurriculumDepartment {

    private Long id;
    private String cdName;
    private Boolean deleted;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public CurriculumDepartment() {}

    public CurriculumDepartment(Long id, String cdName, Boolean deleted,
                                LocalDateTime createdAt, LocalDateTime updatedAt) {
        this.id = id;
        this.cdName = cdName;
        this.deleted = deleted;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getCdName() { return cdName; }
    public void setCdName(String cdName) { this.cdName = cdName; }

    public Boolean getDeleted() { return deleted; }
    public void setDeleted(Boolean deleted) { this.deleted = deleted; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
}
