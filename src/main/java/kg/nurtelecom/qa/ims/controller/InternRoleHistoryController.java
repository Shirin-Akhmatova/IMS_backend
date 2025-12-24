package kg.nurtelecom.qa.ims.controller;

import jakarta.validation.Valid;
import kg.nurtelecom.qa.ims.dto.request.InternRoleHistoryAssignRequestDto;
import kg.nurtelecom.qa.ims.dto.request.InternRoleHistoryEndRequestDto;
import kg.nurtelecom.qa.ims.dto.response.InternRoleHistoryResponseDto;
import kg.nurtelecom.qa.ims.model.InternRoleHistory;
import kg.nurtelecom.qa.ims.repository.InterviewDao;
import kg.nurtelecom.qa.ims.service.InternRoleHistoryService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/intern-role-history")
public class InternRoleHistoryController {

    private final InternRoleHistoryService internRoleHistoryService;

    public InternRoleHistoryController(InternRoleHistoryService internRoleHistoryService) {
        this.internRoleHistoryService = internRoleHistoryService;
    }

    @GetMapping
    public List<InternRoleHistoryResponseDto> getAllHistory() {
        return internRoleHistoryService.getAllHistory();
    }

    @GetMapping("/{id}")
    public InternRoleHistoryResponseDto getById(@PathVariable("id") UUID id) {
        return internRoleHistoryService.getById(id);
    }

    @GetMapping("/intern/{internId}")
    public List<InternRoleHistoryResponseDto> getHistoryByInternId(@PathVariable("internId") UUID internId) {
        return internRoleHistoryService.getHistoryByInternId(internId);
    }

    @GetMapping("/intern/{internId}/current")
    public InternRoleHistoryResponseDto getCurrentRole(@PathVariable("internId") UUID internId) {
        return internRoleHistoryService.getCurrentRoleByInternId(internId);
    }

    @PostMapping("/assign")
    public InternRoleHistoryResponseDto assignRole(@Valid @RequestBody InternRoleHistoryAssignRequestDto request) {
        return internRoleHistoryService.assignRole(request);
    }

    @PutMapping("/{id}/end")
    public InternRoleHistoryResponseDto endRole(
            @PathVariable("id") UUID id,
            @Valid @RequestBody InternRoleHistoryEndRequestDto request) {
        return internRoleHistoryService.endRole(id, request);
    }

    @DeleteMapping("/delete/{id}")
    public void deleteHistory(@PathVariable("id") UUID id) {
        internRoleHistoryService.deleteHistory(id);
    }
}

