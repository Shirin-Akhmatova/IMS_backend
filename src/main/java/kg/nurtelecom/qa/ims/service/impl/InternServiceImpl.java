package kg.nurtelecom.qa.ims.service.impl;

import kg.nurtelecom.qa.ims.dto.response.InternResponseDto;
import kg.nurtelecom.qa.ims.mapper.InternMapper;
import kg.nurtelecom.qa.ims.repository.InternDao;
import kg.nurtelecom.qa.ims.repository.InternTeamHistoryDao;
import kg.nurtelecom.qa.ims.service.InternService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class InternServiceImpl implements InternService {

    private final InternDao internDao;
    private final InternTeamHistoryDao internTeamHistoryDao;

    public InternServiceImpl(
            InternDao internDao,
            InternTeamHistoryDao internTeamHistoryDao
    ) {
        this.internDao = internDao;
        this.internTeamHistoryDao = internTeamHistoryDao;
    }

    @Override
    public List<InternResponseDto> getAll() {
        return InternMapper.toDtoList(internDao.findAll());
    }

    @Override
    public InternResponseDto getById(UUID id) {
        return InternMapper.toDto(
                internDao.findById(id)
                        .orElseThrow(() -> new RuntimeException("Intern not found"))
        );
    }

    @Override
    public void update(UUID internId, UUID teamId) {

    internTeamHistoryDao.closeActive(internId);
    internTeamHistoryDao.save(internId, teamId);
    internDao.updateTeam(internId, teamId);
    }

}
