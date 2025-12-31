package kg.nurtelecom.qa.ims.controller;

import jakarta.validation.Valid;
import kg.nurtelecom.qa.ims.dto.request.CandidateNumberRequestDto;
import kg.nurtelecom.qa.ims.dto.response.ApiResponse;
import kg.nurtelecom.qa.ims.dto.response.CandidateNumberResponseDto;
import kg.nurtelecom.qa.ims.service.CandidateNumberService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/candidate-numbers")
public class CandidateNumberController {

    private static final Logger log = LoggerFactory.getLogger(CandidateNumberController.class);

    private final CandidateNumberService candidateNumberService;

    public CandidateNumberController(CandidateNumberService candidateNumberService) {
        this.candidateNumberService = candidateNumberService;
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<CandidateNumberResponseDto>>> getAll() {
        log.info("[CandidateNumberController] action=getAll - start");
        List<CandidateNumberResponseDto> result = candidateNumberService.getAll();
        log.info("[CandidateNumberController] action=getAll - success, count={}", result.size());
        return ResponseEntity.status(HttpStatus.OK)
                .body(new ApiResponse<>("Candidate numbers retrieved successfully", result));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<CandidateNumberResponseDto>> getById(@PathVariable UUID id) {
        log.info("[CandidateNumberController] action=getById - start, id={}", id);
        CandidateNumberResponseDto result = candidateNumberService.getById(id);
        log.info("[CandidateNumberController] action=getById - success, id={}", id);
        return ResponseEntity.status(HttpStatus.OK)
                .body(new ApiResponse<>("Candidate number found", result));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<CandidateNumberResponseDto>> create(@Valid @RequestBody CandidateNumberRequestDto dto) {
        log.info("[CandidateNumberController] action=create - start, number={}, dateTime={}", dto.number(), dto.dateTime());
        CandidateNumberResponseDto result = candidateNumberService.create(dto);
        log.info("[CandidateNumberController] action=create - success, id={}", result.id());
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new ApiResponse<>("Candidate number created successfully", result));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<CandidateNumberResponseDto>> update(
            @PathVariable UUID id,
            @Valid @RequestBody CandidateNumberRequestDto dto
    ) {
        log.info("[CandidateNumberController] action=update - start, id={}", id);
        CandidateNumberResponseDto result = candidateNumberService.update(id, dto);
        log.info("[CandidateNumberController] action=update - success, id={}", id);
        return ResponseEntity.status(HttpStatus.OK)
                .body(new ApiResponse<>("Candidate number updated successfully", result));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable UUID id) {
        log.info("[CandidateNumberController] action=delete - start, id={}", id);
        candidateNumberService.delete(id);
        log.info("[CandidateNumberController] action=delete - success, id={}", id);
        return ResponseEntity.status(HttpStatus.OK)
                .body(new ApiResponse<>("Candidate number deleted successfully"));
    }
}
