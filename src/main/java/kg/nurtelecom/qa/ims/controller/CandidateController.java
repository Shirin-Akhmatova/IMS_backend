package kg.nurtelecom.qa.ims.controller;

import kg.nurtelecom.qa.ims.dto.response.CandidateResponseDto;
import kg.nurtelecom.qa.ims.dto.request.CandidateRequestDto;
import kg.nurtelecom.qa.ims.service.CandidateService;
import kg.nurtelecom.qa.ims.service.impl.CandidateServiceImpl;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

@RestController
@RequestMapping("/api/candidates")
public class CandidateController {

    private final CandidateService candidateService;

    public CandidateController(CandidateServiceImpl candidateServiceImpl) {
        this.candidateService = candidateServiceImpl;
    }

    @GetMapping
    public List<CandidateResponseDto> getAll() {
        return candidateService.getAllCandidates();
    }

    @GetMapping("/{id}")
    public CandidateResponseDto getById(@PathVariable UUID id) {
        return candidateService.getById(id);
    }

    @PostMapping
    public CandidateResponseDto create(@RequestBody CandidateRequestDto requestDto) {
        return candidateService.createCandidate(requestDto);
    }

    @PutMapping("/{id}")
    public CandidateResponseDto update(
            @PathVariable UUID id,
            @RequestBody CandidateRequestDto requestDto
    ) {
        return candidateService.update(id, requestDto);
    }

    @DeleteMapping("/{id}")
    public void deleteById(@PathVariable UUID id) {
        candidateService.deleteById(id);
    }

    @DeleteMapping
    public void deleteAll() {
        candidateService.deleteAll();
    }
}
