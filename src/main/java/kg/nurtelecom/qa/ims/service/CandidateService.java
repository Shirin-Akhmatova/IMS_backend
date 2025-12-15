package kg.nurtelecom.qa.ims.service;

import kg.nurtelecom.qa.ims.dto.response.CandidateResponseDto;

import java.util.List;

public interface CandidateService {
    List<CandidateResponseDto> getAllCandidates();
}
