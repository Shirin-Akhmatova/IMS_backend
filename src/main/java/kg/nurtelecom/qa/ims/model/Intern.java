package kg.nurtelecom.qa.ims.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

public class Intern {

    private UUID id;

    private boolean excluded;     
    private boolean blackList;    
    private boolean isDeleted;    

    private BigDecimal currentScore;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    private UUID candidateId;     
    private UUID currentTeamId;   
    private UUID roleInTeamId;    
    private UUID departmentId;    

    public Intern() {
    }

    public Intern(
            UUID id,
            boolean excluded,
            boolean blackList,
            boolean isDeleted,
            BigDecimal currentScore,
            LocalDateTime createdAt,
            LocalDateTime updatedAt,
            UUID candidateId,
            UUID currentTeamId,
            UUID roleInTeamId,
            UUID departmentId
    ) {
        this.id = id;
        this.excluded = excluded;
        this.blackList = blackList;
        this.isDeleted = isDeleted;
        this.currentScore = currentScore;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.candidateId = candidateId;
        this.currentTeamId = currentTeamId;
        this.roleInTeamId = roleInTeamId;
        this.departmentId = departmentId;
    }


    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public boolean isExcluded() {
        return excluded;
    }

    public void setExcluded(boolean excluded) {
        this.excluded = excluded;
    }

    public boolean isBlackList() {
        return blackList;
    }

    public void setBlackList(boolean blackList) {
        this.blackList = blackList;
    }

    public boolean isDeleted() {
        return isDeleted;
    }

    public void setDeleted(boolean deleted) {
        isDeleted = deleted;
    }

    public BigDecimal getCurrentScore() {
        return currentScore;
    }

    public void setCurrentScore(BigDecimal currentScore) {
        this.currentScore = currentScore;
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

    public UUID getCurrentTeamId() {
        return currentTeamId;
    }

    public void setCurrentTeamId(UUID currentTeamId) {
        this.currentTeamId = currentTeamId;
    }

    public UUID getRoleInTeamId() {
        return roleInTeamId;
    }

    public void setRoleInTeamId(UUID roleInTeamId) {
        this.roleInTeamId = roleInTeamId;
    }

    public UUID getDepartmentId() {
        return departmentId;
    }

    public void setDepartmentId(UUID departmentId) {
        this.departmentId = departmentId;
    }
}
