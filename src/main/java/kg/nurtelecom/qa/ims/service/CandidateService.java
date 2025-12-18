package kg.nurtelecom.qa.ims.service;

import kg.nurtelecom.qa.ims.dto.response.CandidateResponseDto;
import kg.nurtelecom.qa.ims.dto.request.CandidateRequestDto;

import java.util.List;

public interface CandidateService {
    List<CandidateResponseDto> getAllCandidates();

    CandidateResponseDto createCandidate(CandidateRequestDto requestDto);
}