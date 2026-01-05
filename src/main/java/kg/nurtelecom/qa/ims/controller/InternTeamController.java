package kg.nurtelecom.qa.ims.controller;

import kg.nurtelecom.qa.ims.dto.request.InternTeamRequestDto;
import kg.nurtelecom.qa.ims.dto.response.InternTeamResponseDto;
import kg.nurtelecom.qa.ims.service.InternTeamService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/teams")
public class InternTeamController {

    private final InternTeamService service;

    public InternTeamController(InternTeamService service) {
        this.service = service;
    }

    @GetMapping
    public List<InternTeamResponseDto> get() {
        return service.get();
    }

    @GetMapping("/{id}")
    public InternTeamResponseDto getById(@PathVariable UUID id) {
        return service.getById(id);
    }

    @PostMapping
    public InternTeamResponseDto create(@Valid @RequestBody InternTeamRequestDto dto) {
        return service.create(dto);
    }

    @PutMapping("/{id}")
    public InternTeamResponseDto update(@PathVariable UUID id,
                                        @Valid @RequestBody InternTeamRequestDto dto) {
        return service.update(id, dto);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable UUID id) {
        service.delete(id);
    }
}
