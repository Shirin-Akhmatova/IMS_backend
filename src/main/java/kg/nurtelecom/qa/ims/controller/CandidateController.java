package kg.nurtelecom.qa.ims.controller;

import kg.nurtelecom.qa.ims.dto.response.CandidateResponseDto;
import kg.nurtelecom.qa.ims.service.CandidateService;
import kg.nurtelecom.qa.ims.service.impl.CandidateServiceImpl;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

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
}
