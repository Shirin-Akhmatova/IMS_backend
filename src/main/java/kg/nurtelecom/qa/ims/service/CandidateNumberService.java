package kg.nurtelecom.qa.ims.service;

import kg.nurtelecom.qa.ims.dto.request.CandidateNumberRequestDto;
import kg.nurtelecom.qa.ims.dto.response.CandidateNumberResponseDto;

import java.util.List;
import java.util.UUID;

public interface CandidateNumberService {

    List<CandidateNumberResponseDto> getAll();

    CandidateNumberResponseDto getById(UUID id);

    CandidateNumberResponseDto create(CandidateNumberRequestDto dto);

    CandidateNumberResponseDto update(UUID id, CandidateNumberRequestDto dto);

    void delete(UUID id);
}
