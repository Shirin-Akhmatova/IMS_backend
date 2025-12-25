package kg.nurtelecom.qa.ims.controller;

import jakarta.validation.Valid;
import kg.nurtelecom.qa.ims.dto.request.CandidateNumberRequestDto;
import kg.nurtelecom.qa.ims.dto.response.ApiResponse;
import kg.nurtelecom.qa.ims.dto.response.CandidateNumberResponseDto;
import kg.nurtelecom.qa.ims.service.CandidateNumberService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/candidate-numbers")
public class CandidateNumberController {

    private final CandidateNumberService candidateNumberService;

    public CandidateNumberController(CandidateNumberService candidateNumberService) {
        this.candidateNumberService = candidateNumberService;
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<CandidateNumberResponseDto>>> getAll() {
        return ResponseEntity.status(HttpStatus.OK)
                .body(new ApiResponse<>("Candidate numbers retrieved successfully",
                        candidateNumberService.getAll()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<CandidateNumberResponseDto>> getById(@PathVariable UUID id) {
        return ResponseEntity.status(HttpStatus.OK)
                .body(new ApiResponse<>("Candidate number found",
                        candidateNumberService.getById(id)));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<CandidateNumberResponseDto>> create(
            @Valid @RequestBody CandidateNumberRequestDto dto
    ) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new ApiResponse<>("Candidate number created successfully",
                        candidateNumberService.create(dto)));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<CandidateNumberResponseDto>> update(
            @PathVariable UUID id,
            @Valid @RequestBody CandidateNumberRequestDto dto
    ) {
        return ResponseEntity.status(HttpStatus.OK)
                .body(new ApiResponse<>("Candidate number updated successfully",
                        candidateNumberService.update(id, dto)));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable UUID id) {
        candidateNumberService.delete(id);
        return ResponseEntity.status(HttpStatus.OK)
                .body(new ApiResponse<>("Candidate number deleted successfully"));
    }
}
