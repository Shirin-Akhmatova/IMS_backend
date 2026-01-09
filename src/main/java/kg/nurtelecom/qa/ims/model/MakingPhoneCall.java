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
    private Candidate candidate;
    private SelectionTest selectionTest;
    private CallStatus callStatus;

    public MakingPhoneCall(UUID id, int callCount, String note, boolean isDeleted, LocalDateTime createdAt, LocalDateTime updatedAt, Candidate candidate, SelectionTest selectionTest, CallStatus callStatus) {
        this.id = id;
        this.callCount = callCount;
        this.note = note;
        this.isDeleted = isDeleted;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.candidate = candidate;
        this.selectionTest = selectionTest;
        this.callStatus = callStatus;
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

    public Candidate getCandidate() {
        return candidate;
    }

    public void setCandidate(Candidate candidate) {
        this.candidate = candidate;
    }

    public SelectionTest getSelectionTest() {
        return selectionTest;
    }

    public void setSelectionTest(SelectionTest selectionTest) {
        this.selectionTest = selectionTest;
    }

    public CallStatus getCallStatus() {
        return callStatus;
    }

    public void setCallStatus(CallStatus callStatus) {
        this.callStatus = callStatus;
    }
}
