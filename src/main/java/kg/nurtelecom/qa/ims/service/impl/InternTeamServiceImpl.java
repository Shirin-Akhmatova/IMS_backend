package kg.nurtelecom.qa.ims.service.impl;

import kg.nurtelecom.qa.ims.dto.request.InternTeamRequestDto;
import kg.nurtelecom.qa.ims.dto.response.InternTeamResponseDto;
import kg.nurtelecom.qa.ims.exception.EntityNotFoundException;
import kg.nurtelecom.qa.ims.mapper.InternTeamMapper;
import kg.nurtelecom.qa.ims.model.InternTeam;
import kg.nurtelecom.qa.ims.repository.InternTeamDao;
import kg.nurtelecom.qa.ims.service.InternTeamService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
public class InternTeamServiceImpl implements InternTeamService {

    private static final Logger log =
            LoggerFactory.getLogger(InternTeamServiceImpl.class);

    private final InternTeamDao dao;

    public InternTeamServiceImpl(InternTeamDao dao) {
        this.dao = dao;
    }

    @Override
    public List<InternTeamResponseDto> get() {
        log.info("[InternTeamService] get");
        return InternTeamMapper.toDtoList(dao.findAll());
    }

    @Override
    public InternTeamResponseDto getById(UUID id) {
        log.info("[InternTeamService] getById id={}", id);

        InternTeam team = dao.findById(id)
                .orElseThrow(() ->
                        new EntityNotFoundException("InternTeam", id));

        return InternTeamMapper.toDto(team);
    }

    @Override
    @Transactional
    public InternTeamResponseDto create(InternTeamRequestDto dto) {
        log.info("[InternTeamService] create name={}", dto.name());

        InternTeam team = new InternTeam();
        team.setName(dto.name());

        return InternTeamMapper.toDto(dao.save(team));
    }

    @Override
    @Transactional
    public InternTeamResponseDto update(UUID id, InternTeamRequestDto dto) {
        log.info("[InternTeamService] update id={} name={}", id, dto.name());

        InternTeam team = dao.findById(id)
                .orElseThrow(() ->
                        new EntityNotFoundException("InternTeam", id));

        team.setName(dto.name());
        return InternTeamMapper.toDto(dao.update(team));
    }

    @Override
    @Transactional
    public void delete(UUID id) {
        log.info("[InternTeamService] delete id={}", id);

        boolean deleted = dao.delete(id);
        if (!deleted) {
            throw new EntityNotFoundException("InternTeam", id);
        }
    }
}
