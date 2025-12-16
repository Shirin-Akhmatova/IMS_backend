package kg.nurtelecom.qa.ims.controller;

import kg.nurtelecom.qa.ims.dto.request.CandidateNumberRequestDto;
import kg.nurtelecom.qa.ims.dto.response.CandidateNumberResponseDto;
import kg.nurtelecom.qa.ims.service.CandidateNumberService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/candidate-numbers")
public class CandidateNumberController {

    private final CandidateNumberService candidateNumberService;

    public CandidateNumberController(CandidateNumberService candidateNumberService) {
        this.candidateNumberService = candidateNumberService;
    }

    @GetMapping
    public ResponseEntity<List<CandidateNumberResponseDto>> getAll() {
        return ResponseEntity.ok(candidateNumberService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<CandidateNumberResponseDto> getById(@PathVariable Long id) {
        return ResponseEntity.ok(candidateNumberService.getById(id));
    }

    @PostMapping
    public ResponseEntity<CandidateNumberResponseDto> create(@RequestBody CandidateNumberRequestDto dto) {
        CandidateNumberResponseDto created = candidateNumberService.create(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @PutMapping("/{id}")
    public ResponseEntity<CandidateNumberResponseDto> update(
            @PathVariable Long id,
            @RequestBody CandidateNumberRequestDto dto
    ) {
        return ResponseEntity.ok(candidateNumberService.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        candidateNumberService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
