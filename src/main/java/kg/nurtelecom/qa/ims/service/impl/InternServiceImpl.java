package kg.nurtelecom.qa.ims.service.impl;

import kg.nurtelecom.qa.ims.dto.request.InternCreateRequestDto;
import kg.nurtelecom.qa.ims.dto.response.InternResponseDto;
import kg.nurtelecom.qa.ims.exception.AlreadyExistsException;
import kg.nurtelecom.qa.ims.exception.EntityNotFoundException;
import kg.nurtelecom.qa.ims.mapper.InternMapper;
import kg.nurtelecom.qa.ims.model.Intern;
import kg.nurtelecom.qa.ims.repository.InternDao;
import kg.nurtelecom.qa.ims.repository.InternTeamHistoryDao;
import kg.nurtelecom.qa.ims.service.InternService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
public class InternServiceImpl implements InternService {

    private static final Logger log =
            LoggerFactory.getLogger(InternServiceImpl.class);

    private final InternDao internDao;
    private final InternTeamHistoryDao historyDao;

    public InternServiceImpl(
            InternDao internDao,
            InternTeamHistoryDao historyDao
    ) {
        this.internDao = internDao;
        this.historyDao = historyDao;
    }

    @Override
    public List<InternResponseDto> getAll() {
        log.info("[InternService] getAll");
        return InternMapper.toDtoList(internDao.findAll());
    }

    @Override
    @Transactional
    public InternResponseDto create(InternCreateRequestDto dto) {
        log.info("[InternService] create intern");

        Intern intern = new Intern();
        intern.setCandidateId(dto.candidateId());
        intern.setDepartmentId(dto.departmentId());
        intern.setCurrentTeamId(dto.teamId());
        intern.setExcluded(false);

        Intern saved = internDao.save(intern);
        historyDao.save(saved.getId(), dto.teamId());

        return InternMapper.toDto(saved);
    }

    @Override
    @Transactional
    public InternResponseDto update(UUID internId, UUID teamId) {
        log.info("[InternService] update internId={} teamId={}", internId, teamId);

        Intern intern = internDao.findById(internId)
                .orElseThrow(() ->
                        new EntityNotFoundException("Intern", internId));

        historyDao.closeActive(internId);

        if (!historyDao.save(internId, teamId)) {
            throw new IllegalStateException("History save failed");
        }

        if (!internDao.updateTeam(internId, teamId)) {
            throw new EntityNotFoundException("Intern", internId);
        }

        intern.setCurrentTeamId(teamId);
        return InternMapper.toDto(intern);
    }

    @Override
    public InternResponseDto getById(UUID id) {
        log.info("[InternService] getById id={}", id);

        Intern intern = internDao.findById(id)
                .orElseThrow(() ->
                        new EntityNotFoundException("Intern", id));

        return InternMapper.toDto(intern);
    }

    @Override
    @Transactional
    public void exclude(UUID internId) {
        log.info("[InternService] exclude internId={}", internId);

        Intern intern = internDao.findById(internId)
                .orElseThrow(() ->
                        new EntityNotFoundException("Intern", internId));

        if (intern.isExcluded()) {
            throw new AlreadyExistsException("Intern already excluded");
        }

        historyDao.closeActive(internId);

        if (!internDao.exclude(internId)) {
            throw new IllegalStateException("Exclude failed");
        }
    }
}
