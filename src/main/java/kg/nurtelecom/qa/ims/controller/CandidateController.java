package kg.nurtelecom.qa.ims.controller;

import kg.nurtelecom.qa.ims.dto.response.CandidateResponseDto;
import kg.nurtelecom.qa.ims.dto.request.CandidateRequestDto;
import kg.nurtelecom.qa.ims.service.CandidateService;
import kg.nurtelecom.qa.ims.service.impl.CandidateServiceImpl;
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
    public List<CandidateResponseDto> getAll() {
        return candidateService.getAll();
    }

    @GetMapping("/{id}")
    public CandidateResponseDto getById(@PathVariable UUID id) {
        return candidateService.getById(id);
    }

    @PostMapping
    public CandidateResponseDto create(@RequestBody CandidateRequestDto requestDto) {
        return candidateService.create(requestDto);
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
