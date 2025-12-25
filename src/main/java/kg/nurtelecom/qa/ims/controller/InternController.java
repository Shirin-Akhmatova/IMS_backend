package kg.nurtelecom.qa.ims.controller;

import kg.nurtelecom.qa.ims.dto.request.InternCreateRequestDto;
import kg.nurtelecom.qa.ims.dto.request.InternUpdateTeamRequestDto;
import kg.nurtelecom.qa.ims.dto.response.ApiResponse;
import kg.nurtelecom.qa.ims.dto.response.InternResponseDto;
import kg.nurtelecom.qa.ims.service.InternService;
import jakarta.validation.Valid;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/interns")
public class InternController {

    private static final Logger log =
            LoggerFactory.getLogger(InternController.class);

    private final InternService internService;

    public InternController(InternService internService) {
        this.internService = internService;
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<InternResponseDto>>> getAll() {
        log.info("[InternController] GET /api/interns");

        return ResponseEntity.ok(
                new ApiResponse<>(
                        "Interns fetched successfully",
                        internService.getAll()
                )
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<InternResponseDto>> getById(@PathVariable UUID id) {
        log.info("[InternController] GET /api/interns/{}", id);

        return ResponseEntity.ok(
                new ApiResponse<>(
                        "Intern fetched successfully",
                        internService.getById(id)
                )
        );
    }

    @PostMapping
    public ResponseEntity<ApiResponse<InternResponseDto>> create(
            @Valid @RequestBody InternCreateRequestDto dto
    ) {
        log.info("[InternController] POST /api/interns");

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(
                        new ApiResponse<>(
                                "Intern created successfully",
                                internService.create(dto)
                        )
                );
    }

    @PutMapping("/{id}/team")
    public ResponseEntity<ApiResponse<Void>> updateTeam(
            @PathVariable UUID id,
            @Valid @RequestBody InternUpdateTeamRequestDto dto
    ) {
        log.info("[InternController] PUT /api/interns/{}/team teamId={}", id, dto.teamId());

        internService.update(id, dto.teamId());

        return ResponseEntity.ok(
                new ApiResponse<>("Intern team updated successfully")
        );
    }

    @PatchMapping("/{id}/exclude")
    public ResponseEntity<ApiResponse<Void>> exclude(@PathVariable UUID id) {
        log.info("[InternController] PATCH /api/interns/{}/exclude", id);

        internService.exclude(id);

        return ResponseEntity.ok(
                new ApiResponse<>("Intern excluded successfully")
        );
    }
}
