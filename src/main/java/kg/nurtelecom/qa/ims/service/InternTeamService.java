package kg.nurtelecom.qa.ims.service;

import kg.nurtelecom.qa.ims.dto.response.InternResponse;
import kg.nurtelecom.qa.ims.dto.response.InternHistoryResponse;
import kg.nurtelecom.qa.ims.dto.response.TeamResponse;

import java.util.List;

public interface InternTeamService {

    List<TeamResponse> getAllTeams();

    List<InternResponse> getInternsByTeam(Long teamId);

    void assignInternToTeam(Long internId, Long teamId);

    List<InternHistoryResponse> getInternHistory(Long internId);
}



