package kg.nurtelecom.qa.ims.model;

import java.time.LocalDateTime;

public class AppointmentInterview {

    private Long id;
    private Boolean deleted;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private Long candidateId;
    private Long numberId;

    public AppointmentInterview() {
    }

    public AppointmentInterview(
            Long id, Boolean deleted,
            LocalDateTime createdAt, LocalDateTime updatedAt,
            Long candidateId, Long numberId) {
        this.id = id;
        this.deleted = deleted;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.candidateId = candidateId;
        this.numberId = numberId;
    }

    public Long getId() {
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

    public Long getCandidateId() {
        return candidateId;
    }

    public Long getNumberId() {
        return numberId;
    }

    public void setId(Long id) {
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

    public void setCandidateId(Long candidateId) {
        this.candidateId = candidateId;
    }

    public void setNumberId(Long numberId) {
        this.numberId = numberId;
    }
}
