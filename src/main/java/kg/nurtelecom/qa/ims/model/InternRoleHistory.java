package kg.nurtelecom.qa.ims.model;

import java.time.LocalDateTime;
import java.util.UUID;

public class InternRoleHistory {
    private UUID id;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private Boolean isDeleted;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    private UUID internId;
    private UUID internRoleId;

    public InternRoleHistory() {
    }

    public InternRoleHistory(UUID internRoleId, UUID internId, LocalDateTime updatedAt, LocalDateTime createdAt, Boolean isDeleted, LocalDateTime endTime, LocalDateTime startTime, UUID id) {
        this.internRoleId = internRoleId;
        this.internId = internId;
        this.updatedAt = updatedAt;
        this.createdAt = createdAt;
        this.isDeleted = isDeleted;
        this.endTime = endTime;
        this.startTime = startTime;
        this.id = id;
    }

    public UUID getId() {
        return id;
    }

    public LocalDateTime getStartTime() {
        return startTime;
    }

    public LocalDateTime getEndTime() {
        return endTime;
    }

    public Boolean getDeleted() {
        return isDeleted;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public UUID getInternId() {
        return internId;
    }

    public UUID getInternRoleId() {
        return internRoleId;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public void setStartTime(LocalDateTime startTime) {
        this.startTime = startTime;
    }

    public void setEndTime(LocalDateTime endTime) {
        this.endTime = endTime;
    }

    public void setDeleted(Boolean deleted) {
        isDeleted = deleted;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }

    public void setInternId(UUID internId) {
        this.internId = internId;
    }

    public void setInternRoleId(UUID internRoleId) {
        this.internRoleId = internRoleId;
    }
}
