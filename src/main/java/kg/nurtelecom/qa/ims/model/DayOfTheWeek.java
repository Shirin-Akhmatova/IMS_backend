package kg.nurtelecom.qa.ims.model;

import java.time.LocalDateTime;
import java.util.UUID;

public class DayOfTheWeek {

    private UUID id;
    private String dayWeekName;
    private Boolean deleted;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public DayOfTheWeek(UUID id, String dayWeekName, Boolean deleted,
                        LocalDateTime createdAt, LocalDateTime updatedAt) {
        this.id = id;
        this.dayWeekName = dayWeekName;
        this.deleted = deleted;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public DayOfTheWeek() {}

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getDayWeekName() {
        return dayWeekName;
    }

    public void setDayWeekName(String dayWeekName) {
        this.dayWeekName = dayWeekName;
    }

    public Boolean getDeleted() {
        return deleted;
    }

    public void setDeleted(Boolean deleted) {
        this.deleted = deleted;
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
}
