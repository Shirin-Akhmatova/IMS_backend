package kg.nurtelecom.qa.ims.service.impl;

import kg.nurtelecom.qa.ims.dto.request.InternRoleRequestDto;
import kg.nurtelecom.qa.ims.dto.response.InternRoleResponseDto;
import kg.nurtelecom.qa.ims.exception.EntityNotFoundException;
import kg.nurtelecom.qa.ims.mapper.InternRoleMapper;
import kg.nurtelecom.qa.ims.model.InternRole;
import kg.nurtelecom.qa.ims.repository.InternRoleDao;
import kg.nurtelecom.qa.ims.service.InternRoleService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class InternRoleServiceImpl implements InternRoleService {

    private static final Logger log = LoggerFactory.getLogger(InternRoleServiceImpl.class);
    private final InternRoleDao internRoleDao;

    public InternRoleServiceImpl(InternRoleDao internRoleDao) {
        this.internRoleDao = internRoleDao;
    }


    @Override
    public List<InternRoleResponseDto> getAll() {
        log.debug("Fetching all intern roles");
        List<InternRoleResponseDto> internRoles = InternRoleMapper.toDtoList(internRoleDao.findAll());
        log.info("Retrieved {} intern roles",  internRoles.size());
        return internRoles;
    }


    @Override
    public InternRoleResponseDto getById(UUID id) {
        log.debug("Fetching intern role with id: {}", id);
        InternRole internRole = internRoleDao.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("InternRole not found with id: ", id));
        log.info("Retrieved intern role: {}", internRole);
        return InternRoleMapper.toDto(internRole);
    }


    @Override
    public InternRoleResponseDto create(InternRoleRequestDto dto) {
        log.debug("Creating intern role with title: {}", dto.name());
        InternRole internRole = internRoleDao.save(InternRoleMapper.toEntity(dto));
        log.info("Created intern role with id: {}", internRole.getId());
        return InternRoleMapper.toDto(internRole);
    }

    @Override
    public InternRoleResponseDto update(UUID id, InternRoleRequestDto dto) {
        log.debug("Updating intern role with id: {}", id);
        InternRole internRole = internRoleDao.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("InternRole not found with id: ", id));

        InternRoleMapper.updateEntityFromRequest(internRole, dto);
        InternRole updateInternRole = internRoleDao.update(internRole);
        log.info("Intern role updated successfully: id={}, new title={}", id, dto.name());
        return InternRoleMapper.toDto(updateInternRole);
    }

    @Override
    public void delete(UUID id) {
        log.debug("Deleting intern role with id: {}", id);
        InternRole internRole = internRoleDao.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("InternRole not found with id: ", id));

        internRoleDao.deleteById(id);
        log.debug("Intern role deleted successfully: id={}, title={}", id, internRole.getName());
    }
}
