package kg.nurtelecom.qa.ims.service.impl;

import kg.nurtelecom.qa.ims.dto.request.InternRoleRequestDto;
import kg.nurtelecom.qa.ims.dto.response.InternRoleResponseDto;
import kg.nurtelecom.qa.ims.mapper.InternRoleMapper;
import kg.nurtelecom.qa.ims.model.InternRole;
import kg.nurtelecom.qa.ims.repository.InternRoleDao;
import kg.nurtelecom.qa.ims.service.InternRoleService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class InternRoleServiceImpl implements InternRoleService {

    private final InternRoleDao internRoleDao;

    public InternRoleServiceImpl(InternRoleDao internRoleDao) {
        this.internRoleDao = internRoleDao;
    }


    @Override
    public List<InternRoleResponseDto> getAll() {
        return InternRoleMapper.toDtoList(internRoleDao.findAll());
    }


    @Override
    public InternRoleResponseDto getById(UUID id) {
        InternRole internRole = internRoleDao.findById(id)
                .orElseThrow(() -> new RuntimeException("InternRole not found with id: " + id));
        return InternRoleMapper.toDto(internRole);
    }


    @Override
    public InternRoleResponseDto create(InternRoleRequestDto dto) {
        InternRole internRole = internRoleDao.save(InternRoleMapper.toEntity(dto));
        return InternRoleMapper.toDto(internRole);
    }

    @Override
    public InternRoleResponseDto update(UUID id, InternRoleRequestDto dto) {
        InternRole internRole = internRoleDao.findById(id)
                .orElseThrow(() -> new RuntimeException("InternRole not found with id: " + id));

        InternRoleMapper.updateEntityFromRequest(internRole, dto);
        return InternRoleMapper.toDto(internRoleDao.update(internRole));
    }

    @Override
    public void delete(UUID id) {
        InternRole internRole = internRoleDao.findById(id)
                .orElseThrow(() -> new RuntimeException("InternRole not found with id: " + id));

        internRoleDao.deleteById(id);
    }
}
