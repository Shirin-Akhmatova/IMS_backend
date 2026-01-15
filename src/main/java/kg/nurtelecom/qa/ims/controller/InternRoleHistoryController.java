package kg.nurtelecom.qa.ims.controller;

import jakarta.validation.Valid;
import kg.nurtelecom.qa.ims.dto.request.InternRoleHistoryAssignRequestDto;
import kg.nurtelecom.qa.ims.dto.request.InternRoleHistoryEndRequestDto;
import kg.nurtelecom.qa.ims.dto.response.ApiResponse;
import kg.nurtelecom.qa.ims.dto.response.InternRoleHistoryResponseDto;
import kg.nurtelecom.qa.ims.model.InternRoleHistory;
import kg.nurtelecom.qa.ims.repository.InterviewDao;
import kg.nurtelecom.qa.ims.service.InternRoleHistoryService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/intern-role-history")
public class InternRoleHistoryController {

    private static final Logger log = LoggerFactory.getLogger(InternRoleHistoryController.class);
    private final InternRoleHistoryService internRoleHistoryService;

    public InternRoleHistoryController(InternRoleHistoryService internRoleHistoryService) {
        this.internRoleHistoryService = internRoleHistoryService;
    }

    @GetMapping
    public ResponseEntity<ApiResponse< List<InternRoleHistoryResponseDto>>> getAllHistory() {
        log.info("GET /api/intern-role-history - Fetching all intern role history records");
        return ResponseEntity.status(HttpStatus.OK)
                .body(new ApiResponse<>("Intern role history retrieved successfully", internRoleHistoryService.getAllHistory()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<InternRoleHistoryResponseDto>> getById(@PathVariable("id") UUID id) {
        log.info("GET /api/intern-role-history/{} - Fetching intern role history by id", id);
        return ResponseEntity.status(HttpStatus.OK)
                .body(new ApiResponse<>("Intern role history found", internRoleHistoryService.getById(id)));
    }

    @GetMapping("/intern/{internId}")
    public ResponseEntity<ApiResponse<List<InternRoleHistoryResponseDto>>> getHistoryByInternId(@PathVariable("internId") UUID internId) {
        log.info("GET /api/intern-role-history/intern/{} - Fetching role history for intern", internId);
        return ResponseEntity.status(HttpStatus.OK)
                .body(new ApiResponse<>("Intern role history retrieved successfully", internRoleHistoryService.getHistoryByInternId(internId)));
    }

    @GetMapping("/intern/{internId}/current")
    public ResponseEntity<ApiResponse<InternRoleHistoryResponseDto>> getCurrentRole(@PathVariable("internId") UUID internId) {
        log.info("GET /api/intern-role-history/intern/{}/current - Fetching current role for intern", internId);
        return ResponseEntity.status(HttpStatus.OK)
                .body(new ApiResponse<>("Current intern role retrieved successfully", internRoleHistoryService.getCurrentRoleByInternId(internId)));
    }

    @PostMapping("/assign")
    public ResponseEntity<ApiResponse<InternRoleHistoryResponseDto>> assignRole(@Valid @RequestBody InternRoleHistoryAssignRequestDto request) {
        log.info("POST /api/intern-role-history/assign - Assigning role: internId={}, roleId={}",request.internId(), request.internRoleId());
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new ApiResponse<>("Intern role assigned successfully", internRoleHistoryService.assignRole(request)));
    }

    @PutMapping("/{id}/end")
    public ResponseEntity<ApiResponse<InternRoleHistoryResponseDto>> endRole(
            @PathVariable("id") UUID id,
            @Valid @RequestBody InternRoleHistoryEndRequestDto request) {
        log.info("PUT /api/intern-role-history/{}/end - Ending role for intern with endTime: {}",
                id, request.endTime());
        return ResponseEntity.status(HttpStatus.OK)
                .body(new ApiResponse<>("Intern role ended successfully", internRoleHistoryService.endRole(id, request)));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteHistory(@PathVariable("id") UUID id) {
        log.info("DELETE /api/intern-role-history/{} - Deleting intern role history", id);
        internRoleHistoryService.deleteHistory(id);
        return ResponseEntity.status(HttpStatus.OK).body(new ApiResponse<>("Intern role history deleted successfully"));
    }
}

