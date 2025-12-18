package kg.nurtelecom.qa.ims.service;

import kg.nurtelecom.qa.ims.dto.response.CandidateResponseDto;
import kg.nurtelecom.qa.ims.dto.request.CandidateRequestDto;

import java.util.List;
import java.util.UUID;

public interface CandidateService {
    List<CandidateResponseDto> getAll();

    CandidateResponseDto getById(UUID id);

    CandidateResponseDto create(CandidateRequestDto requestDto);

    CandidateResponseDto update(UUID id, CandidateRequestDto requestDto);

    void deleteById(UUID id);

    void deleteAll();
}