package kg.nurtelecom.qa.ims.controller;

import jakarta.validation.Valid;
import kg.nurtelecom.qa.ims.dto.response.ApiResponse;
import kg.nurtelecom.qa.ims.dto.response.CandidateResponseDto;
import kg.nurtelecom.qa.ims.dto.request.CandidateRequestDto;
import kg.nurtelecom.qa.ims.service.CandidateService;
import kg.nurtelecom.qa.ims.service.impl.CandidateServiceImpl;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/candidates")
public class CandidateController {

    private final CandidateService candidateService;

    public CandidateController(CandidateServiceImpl candidateServiceImpl) {
        this.candidateService = candidateServiceImpl;
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<CandidateResponseDto>>> getAll() {
        return ResponseEntity.status(HttpStatus.OK)
                .body(new ApiResponse<>("Candidates get successfully", candidateService.getAll()));

    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<CandidateResponseDto>> getById(@PathVariable UUID id) {
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(new ApiResponse<>("Candidate get successfully", candidateService.getById(id)));

    }

    @PostMapping
    public ResponseEntity<ApiResponse<CandidateResponseDto>> create(@Valid @RequestBody CandidateRequestDto requestDto) {
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(new ApiResponse<>("Candidate created successfully", candidateService.create(requestDto)));

    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<CandidateResponseDto>> update(
            @PathVariable UUID id,
            @Valid @RequestBody CandidateRequestDto requestDto
    ) {
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(new ApiResponse<>("Candidate updated successfully", candidateService.update(id, requestDto)));

    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteById(@PathVariable UUID id) {

        candidateService.deleteById(id);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(new ApiResponse<>("Candidate deleted successfully"));
    }

    @DeleteMapping
    public ResponseEntity<ApiResponse<Void>> deleteAll() {

        candidateService.deleteAll();
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(new ApiResponse<>("All candidates deleted successfully"));
    }
}
