package kg.nurtelecom.qa.ims.controller;

import kg.nurtelecom.qa.ims.dto.request.InternUpdateTeamRequestDto;
import kg.nurtelecom.qa.ims.dto.response.InternResponseDto;
import kg.nurtelecom.qa.ims.service.InternService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/interns")
public class InternController {

    private final InternService internService;

    public InternController(InternService internService) {
        this.internService = internService;
    }

    @GetMapping
    public List<InternResponseDto> get() {
        return internService.getAll();
    }

    @PutMapping("/{id}/team")
    public void update(
            @PathVariable UUID id,
            @RequestBody @Valid InternUpdateTeamRequestDto request
    ) {
        internService.update(id, request.teamId());
    }
}


