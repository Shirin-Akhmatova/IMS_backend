package kg.nurtelecom.qa.ims.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

public class SelectionTest {

    private UUID id;
    private LocalDateTime startTest;
    private LocalDateTime endTest;
    private String durationTest;
    private BigDecimal scores;
    private Boolean passedTest;
    private Boolean deleted;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private UUID candidateId;

    public SelectionTest() {
    }

    public SelectionTest(
            UUID id, LocalDateTime startTest, LocalDateTime endTest, String durationTest,
            BigDecimal scores, Boolean passedTest, Boolean deleted, LocalDateTime createdAt,
            LocalDateTime updatedAt, UUID candidateId) {
        this.id = id;
        this.startTest = startTest;
        this.endTest = endTest;
        this.durationTest = durationTest;
        this.scores = scores;
        this.passedTest = passedTest;
        this.deleted = deleted;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.candidateId = candidateId;
    }

    public UUID getId() {
        return id;
    }

    public LocalDateTime getStartTest() {
        return startTest;
    }

    public LocalDateTime getEndTest() {
        return endTest;
    }

    public String getDurationTest() {
        return durationTest;
    }

    public BigDecimal getScores() {
        return scores;
    }

    public Boolean getPassedTest() {
        return passedTest;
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

    public void setId(UUID id) {
        this.id = id;
    }

    public void setStartTest(LocalDateTime startTest) {
        this.startTest = startTest;
    }

    public void setEndTest(LocalDateTime endTest) {
        this.endTest = endTest;
    }

    public void setDurationTest(String durationTest) {
        this.durationTest = durationTest;
    }

    public void setScores(BigDecimal scores) {
        this.scores = scores;
    }

    public void setPassedTest(Boolean passedTest) {
        this.passedTest = passedTest;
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
}
