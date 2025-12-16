package kg.nurtelecom.qa.ims.service.impl;

import kg.nurtelecom.qa.ims.dto.response.InternResponse;
import kg.nurtelecom.qa.ims.dto.response.InternHistoryResponse;
import kg.nurtelecom.qa.ims.dto.response.TeamResponse;
import kg.nurtelecom.qa.ims.model.Intern;
import kg.nurtelecom.qa.ims.model.InternTeamHistory;
import kg.nurtelecom.qa.ims.repository.InternRepository;
import kg.nurtelecom.qa.ims.repository.InternTeamRepository;
import kg.nurtelecom.qa.ims.repository.InternTeamHistoryRepository;
import kg.nurtelecom.qa.ims.service.InternTeamService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class InternTeamServiceImpl implements InternTeamService {

    private final InternRepository internRepo;
    private final InternTeamRepository teamRepo;
    private final InternTeamHistoryRepository historyRepo;

    public InternTeamServiceImpl(
            InternRepository internRepo,
            InternTeamRepository teamRepo,
            InternTeamHistoryRepository historyRepo
    ) {
        this.internRepo = internRepo;
        this.teamRepo = teamRepo;
        this.historyRepo = historyRepo;
    }

    @Override
    public List<TeamResponse> getAllTeams() {
        return teamRepo.findAll()
                .stream()
                .map(t -> new TeamResponse(t.getId(), t.getName()))
                .collect(Collectors.toList());
    }

    @Override
    public List<InternResponse> getInternsByTeam(Long teamId) {
        List<Intern> interns = internRepo.findByCurrentTeamId(teamId);

        return interns.stream()
                .map(i -> new InternResponse(
                        i.getId(),
                        i.getCurrentScore(),
                        i.getExcluded(),
                        i.getBlackList(),
                        i.getCurrentTeamId()
                ))
                .collect(Collectors.toList());
    }

    @Override
    public void assignInternToTeam(Long internId, Long teamId) {
        // check intern exists
        internRepo.findById(internId)
                .orElseThrow(() -> new IllegalArgumentException("Intern not found: " + internId));

        // check team exists
        teamRepo.findById(teamId)
                .orElseThrow(() -> new IllegalArgumentException("Team not found: " + teamId));

        // close previous active history
        historyRepo.closeActive(internId);

        // update intern team
        internRepo.updateCurrentTeam(internId, teamId);

        // add new history record
        historyRepo.insert(internId, teamId);
    }

    @Override
    public List<InternHistoryResponse> getInternHistory(Long internId) {
        List<InternTeamHistory> history = historyRepo.findByInternId(internId);

        return history.stream()
                .map(h -> new InternHistoryResponse(
                        h.getTeamId(),
                        h.getStartTime(),
                        h.getEndTime()
                ))
                .collect(Collectors.toList());
    }
}
