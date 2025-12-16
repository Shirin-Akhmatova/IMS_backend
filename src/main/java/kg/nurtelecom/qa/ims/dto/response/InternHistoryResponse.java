package kg.nurtelecom.qa.ims.dto.response;

import java.time.LocalDateTime;

public class InternHistoryResponse {
    private Long teamId;
    private LocalDateTime startTime;
    private LocalDateTime endTime;

    public InternHistoryResponse() {}

    public InternHistoryResponse(Long teamId, LocalDateTime startTime, LocalDateTime endTime) {
        this.teamId = teamId;
        this.startTime = startTime;
        this.endTime = endTime;
    }

    public Long getTeamId() {
        return teamId;
    }

    public LocalDateTime getStartTime() {
        return startTime;
    }

    public LocalDateTime getEndTime() {
        return endTime;
    }
}

