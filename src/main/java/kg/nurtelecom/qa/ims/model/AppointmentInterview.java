package kg.nurtelecom.qa.ims.model;

import java.time.LocalDateTime;
import java.util.UUID;

public class AppointmentInterview {

    private UUID id;
    private Boolean deleted;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private UUID candidateId;
    private UUID numberId;

    public AppointmentInterview() {
    }

    public AppointmentInterview(
            UUID id, Boolean deleted,
            LocalDateTime createdAt, LocalDateTime updatedAt,
            UUID candidateId, UUID numberId) {
        this.id = id;
        this.deleted = deleted;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.candidateId = candidateId;
        this.numberId = numberId;
    }

    public UUID getId() {
        return id;
    }

    public Boolean getDeleted() {
        return deleted;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public UUID getCandidateId() {
        return candidateId;
    }

    public UUID getNumberId() {
        return numberId;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public void setDeleted(Boolean deleted) {
        this.deleted = deleted;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }

    public void setCandidateId(UUID candidateId) {
        this.candidateId = candidateId;
    }

    public void setNumberId(UUID numberId) {
        this.numberId = numberId;
    }
}
