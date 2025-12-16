package kg.nurtelecom.qa.ims.controller;

import kg.nurtelecom.qa.ims.dto.response.TeamResponse;
import kg.nurtelecom.qa.ims.dto.response.InternResponse;
import kg.nurtelecom.qa.ims.service.InternTeamService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/teams")
public class InternTeamController {

    private final InternTeamService service;

    public InternTeamController(InternTeamService service) {
        this.service = service;
    }

    // Получить список всех команд
    @GetMapping
    public List<TeamResponse> getAllTeams() {
        return service.getAllTeams();
    }

    // Получить всех интернов в команде
    @GetMapping("/{teamId}/interns")
    public List<InternResponse> getInternsInTeam(@PathVariable Long teamId) {
        return service.getInternsByTeam(teamId);
    }

    // Назначить интерна в команду
    @PostMapping("/{teamId}/interns/{internId}")
    public void assignInternToTeam(@PathVariable Long teamId,
                                   @PathVariable Long internId) {
        service.assignInternToTeam(internId, teamId);
    }
}
