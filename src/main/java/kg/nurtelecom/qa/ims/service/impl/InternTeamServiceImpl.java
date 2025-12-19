package kg.nurtelecom.qa.ims.service.impl;

import kg.nurtelecom.qa.ims.dto.request.InternTeamRequestDto;
import kg.nurtelecom.qa.ims.dto.response.InternTeamResponseDto;
import kg.nurtelecom.qa.ims.mapper.InternTeamMapper;
import kg.nurtelecom.qa.ims.model.InternTeam;
import kg.nurtelecom.qa.ims.repository.InternTeamDao;
import kg.nurtelecom.qa.ims.service.InternTeamService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class InternTeamServiceImpl implements InternTeamService {

    private final InternTeamDao dao;

    public InternTeamServiceImpl(InternTeamDao dao) {
        this.dao = dao;
    }

    @Override
    public List<InternTeamResponseDto> get() {
        return InternTeamMapper.toDtoList(dao.findAll());
    }

    @Override
    public InternTeamResponseDto getById(UUID id) {
        InternTeam team = dao.findById(id)
                .orElseThrow(() -> new RuntimeException("Team not found"));
        return InternTeamMapper.toDto(team);
    }

    @Override
    public InternTeamResponseDto create(InternTeamRequestDto dto) {
        InternTeam team = new InternTeam();
        team.setName(dto.name());

        return InternTeamMapper.toDto(dao.save(team));
    }

    @Override
    public InternTeamResponseDto update(UUID id, InternTeamRequestDto dto) {
        InternTeam team = dao.findById(id)
                .orElseThrow(() -> new RuntimeException("Team not found"));

        team.setName(dto.name());
        return InternTeamMapper.toDto(dao.update(team));
    }

    @Override
    public void delete(UUID id) {
        dao.delete(id);
    }
}

