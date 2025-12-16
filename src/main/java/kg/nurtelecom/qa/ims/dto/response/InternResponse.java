package kg.nurtelecom.qa.ims.dto.response;


import java.math.BigDecimal;

public class InternResponse {
    private Long id;
    private BigDecimal currentScore;
    private Boolean excluded;
    private Boolean blackList;
    private Long currentTeamId;

    public InternResponse() {}

    public InternResponse(Long id, BigDecimal currentScore, Boolean excluded,
                          Boolean blackList, Long currentTeamId) {
        this.id = id;
        this.currentScore = currentScore;
        this.excluded = excluded;
        this.blackList = blackList;
        this.currentTeamId = currentTeamId;
    }

    public Long getId() {
        return id;
    }

    public BigDecimal getCurrentScore() {
        return currentScore;
    }

    public Boolean getExcluded() {
        return excluded;
    }

    public Boolean getBlackList() {
        return blackList;
    }

    public Long getCurrentTeamId() {
        return currentTeamId;
    }
}
