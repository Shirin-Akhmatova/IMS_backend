package kg.nurtelecom.qa.ims.model;

import java.util.UUID;
import java.time.LocalDateTime;

public class MakingPhoneCall {
    private UUID id;
    private int callCount;
    private String note;
    private boolean isDeleted;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private UUID candidateId;
    private UUID selectionTestId;
    private UUID callStatusId;

    public MakingPhoneCall(UUID id, int callCount, String note, boolean isDeleted, LocalDateTime createdAt, LocalDateTime updatedAt, UUID candidateId, UUID selectionTestId, UUID callStatusId) {
        this.id = id;
        this.callCount = callCount;
        this.note = note;
        this.isDeleted = isDeleted;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.candidateId = candidateId;
        this.selectionTestId = selectionTestId;
        this.callStatusId = callStatusId;
    }

    public MakingPhoneCall() {
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public int getCallCount() {
        return callCount;
    }

    public void setCallCount(int callCount) {
        this.callCount = callCount;
    }

    public String getNote() {
        return note;
    }

    public void setNote(String note) {
        this.note = note;
    }

    public boolean isDeleted() {
        return isDeleted;
    }

    public void setDeleted(boolean deleted) {
        isDeleted = deleted;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }

    public UUID getCandidateId() {
        return candidateId;
    }

    public void setCandidateId(UUID candidateId) {
        this.candidateId = candidateId;
    }

    public UUID getSelectionTestId() {
        return selectionTestId;
    }

    public void setSelectionTestId(UUID selectionTestId) {
        this.selectionTestId = selectionTestId;
    }

    public UUID getCallStatusId() {
        return callStatusId;
    }

    public void setCallStatusId(UUID callStatusId) {
        this.callStatusId = callStatusId;
    }
}
