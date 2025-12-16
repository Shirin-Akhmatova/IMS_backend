package kg.nurtelecom.qa.ims.service;

import kg.nurtelecom.qa.ims.dto.request.CandidateNumberRequestDto;
import kg.nurtelecom.qa.ims.dto.response.CandidateNumberResponseDto;

import java.util.List;

public interface CandidateNumberService {

    List<CandidateNumberResponseDto> getAll();

    CandidateNumberResponseDto getById(Long id);

    CandidateNumberResponseDto create(CandidateNumberRequestDto dto);

    CandidateNumberResponseDto update(Long id, CandidateNumberRequestDto dto);

    void delete(Long id);
}
