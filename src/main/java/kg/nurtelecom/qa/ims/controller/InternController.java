package kg.nurtelecom.qa.ims.controller;

import kg.nurtelecom.qa.ims.dto.response.InternHistoryResponse;
import kg.nurtelecom.qa.ims.service.InternTeamService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/interns")
public class InternController {

    private final InternTeamService service;

    public InternController(InternTeamService service) {
        this.service = service;
    }

    @GetMapping("/{internId}/history")
    public List<InternHistoryResponse> getInternHistory(@PathVariable Long internId) {
        return service.getInternHistory(internId);
    }
}

