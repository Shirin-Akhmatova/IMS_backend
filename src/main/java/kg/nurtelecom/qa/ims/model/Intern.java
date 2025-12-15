package kg.nurtelecom.qa.ims.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Intern {

    private Long id;
    private Boolean excluded;
    private BigDecimal currentScore;
    private Boolean blackList;
    private Boolean deleted;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private Long candidateId;
    private Long currentTeamId;
    private Long roleInTeamId;
    private Long departmentId;

    public Intern() {}

    public Long getId() {
        return id;
    }

    public Boolean getExcluded() {
        return excluded;
    }

    public BigDecimal getCurrentScore() {
        return currentScore;
    }

    public Boolean getBlackList() {
        return blackList;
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

    public Long getCurrentTeamId() {
        return currentTeamId;
    }

    public Long getRoleInTeamId() {
        return roleInTeamId;
    }

    public Long getDepartmentId() {
        return departmentId;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setExcluded(Boolean excluded) {
        this.excluded = excluded;
    }

    public void setCurrentScore(BigDecimal currentScore) {
        this.currentScore = currentScore;
    }

    public void setBlackList(Boolean blackList) {
        this.blackList = blackList;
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

    public void setCurrentTeamId(Long currentTeamId) {
        this.currentTeamId = currentTeamId;
    }

    public void setRoleInTeamId(Long roleInTeamId) {
        this.roleInTeamId = roleInTeamId;
    }

    public void setDepartmentId(Long departmentId) {
        this.departmentId = departmentId;
    }
}
