package kg.nurtelecom.qa.ims.service.impl;

import kg.nurtelecom.qa.ims.dto.request.InternRoleRequestDto;
import kg.nurtelecom.qa.ims.dto.response.InternRoleResponseDto;
import kg.nurtelecom.qa.ims.mapper.InternRoleMapper;
import kg.nurtelecom.qa.ims.model.InternRole;
import kg.nurtelecom.qa.ims.repository.InternRoleDao;
import kg.nurtelecom.qa.ims.service.InternRoleService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class InternRoleServiceImpl implements InternRoleService {

    private final InternRoleDao internRoleDao;

    public InternRoleServiceImpl(InternRoleDao internRoleDao) {
        this.internRoleDao = internRoleDao;
    }

    @Override
    public InternRoleResponseDto createInternRole(InternRoleRequestDto dto) {
        InternRole internRole = internRoleDao.save(InternRoleMapper.toEntity(dto));
        return InternRoleMapper.toDto(internRole);
    }

    @Override
    public InternRoleResponseDto getById(Long id) {
        InternRole internRole = internRoleDao.findById(id)
                .orElseThrow(() -> new RuntimeException("InternRole not found with id: " + id));
        return InternRoleMapper.toDto(internRole);
    }

    @Override
    public List<InternRoleResponseDto> getAllInternRoles() {
        return InternRoleMapper.toDtoList(internRoleDao.findAll());
    }

    @Override
    public InternRoleResponseDto updateInternRole(Long id, InternRoleRequestDto dto) {
        InternRole internRole = internRoleDao.findById(id)
                .orElseThrow(() -> new RuntimeException("InternRole not found with id: " + id));

        InternRoleMapper.updateEntityFromRequest(internRole, dto);
        return InternRoleMapper.toDto(internRoleDao.update(internRole));
    }

    @Override
    public void deleteInternRole(Long id) {
        InternRole internRole = internRoleDao.findById(id)
                .orElseThrow(() -> new RuntimeException("InternRole not found with id: " + id));

        internRoleDao.deleteById(id);
    }
}
