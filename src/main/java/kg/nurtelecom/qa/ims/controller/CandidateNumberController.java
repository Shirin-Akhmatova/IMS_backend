package kg.nurtelecom.qa.ims.controller;

import jakarta.validation.Valid;
import kg.nurtelecom.qa.ims.dto.request.CandidateNumberRequestDto;
import kg.nurtelecom.qa.ims.dto.response.CandidateNumberResponseDto;
import kg.nurtelecom.qa.ims.service.CandidateNumberService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/candidate-numbers")
public class    CandidateNumberController {

    private final CandidateNumberService candidateNumberService;

    public CandidateNumberController(CandidateNumberService candidateNumberService) {
        this.candidateNumberService = candidateNumberService;
    }

    @GetMapping
    public ResponseEntity<List<CandidateNumberResponseDto>> getAll() {
        return ResponseEntity.ok(candidateNumberService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<CandidateNumberResponseDto> getById(@PathVariable UUID id) {
        return ResponseEntity.ok(candidateNumberService.getById(id));
    }

    @PostMapping
    public ResponseEntity<CandidateNumberResponseDto> create(@Valid @RequestBody CandidateNumberRequestDto dto) {
        CandidateNumberResponseDto created = candidateNumberService.create(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @PutMapping("/{id}")
    public ResponseEntity<CandidateNumberResponseDto> update(
            @PathVariable UUID id,
            @Valid @RequestBody CandidateNumberRequestDto dto
    ) {
        return ResponseEntity.ok(candidateNumberService.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        candidateNumberService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
