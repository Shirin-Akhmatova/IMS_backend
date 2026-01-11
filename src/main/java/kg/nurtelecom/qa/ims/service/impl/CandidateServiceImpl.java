package kg.nurtelecom.qa.ims.service.impl;

import kg.nurtelecom.qa.ims.dto.response.CandidateResponseDto;
import kg.nurtelecom.qa.ims.dto.request.CandidateRequestDto;
import kg.nurtelecom.qa.ims.mapper.CandidateMapper;
import kg.nurtelecom.qa.ims.model.Candidate;
import kg.nurtelecom.qa.ims.model.Department;
import kg.nurtelecom.qa.ims.repository.CandidateDao;
import kg.nurtelecom.qa.ims.repository.DepartmentDao;
import kg.nurtelecom.qa.ims.service.CandidateService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
public class CandidateServiceImpl implements CandidateService {

    private final CandidateDao candidateDao;
    private final DepartmentDao departmentDao;

    public CandidateServiceImpl( CandidateDao candidateDao, DepartmentDao departmentDao) {
        this.candidateDao = candidateDao;
        this.departmentDao = departmentDao;
    }

    @Override
    public List<CandidateResponseDto> getAll() {
        List<Candidate> candidates = candidateDao.findAll();
        return CandidateMapper.toDtoList(candidates);

    }

    @Override
    public CandidateResponseDto getById(UUID id) {
        Candidate candidate = candidateDao.findById(id)
                .orElseThrow(() -> new RuntimeException("Candidate not found"));

        return CandidateMapper.toDto(candidate);
    }



    @Override
    public CandidateResponseDto create(CandidateRequestDto dto) {

        Candidate candidate = CandidateMapper.toEntity(dto);

        Department department = departmentDao.findById(dto.departmentId())
                        .orElseThrow(() -> new RuntimeException("Department not found" +  dto.departmentId()));
        candidate.setDepartment(department);

        candidate.setCreatedAt(LocalDateTime.now());
        candidate.setUpdatedAt(LocalDateTime.now());
        candidate.setDeleted(false);

        Candidate saved = candidateDao.save(candidate);

        return CandidateMapper.toDto(saved);
    }

    @Override
    public CandidateResponseDto update(UUID id, CandidateRequestDto requestDto) {

        Candidate candidate = candidateDao.findById(id)
                .orElseThrow(() -> new RuntimeException("Candidate not found"));

        CandidateMapper.updateEntityFromRequest(requestDto, candidate);
        candidate.setUpdatedAt(LocalDateTime.now());

        Candidate updated = candidateDao.update(candidate);

        return CandidateMapper.toDto(updated);
    }

    @Override
    public void deleteById(UUID id) {
        candidateDao.deleteById(id);
    }

    @Override
    public void deleteAll() {
        candidateDao.deleteAll();
    }
}
