package kg.nurtelecom.qa.ims.service.impl;

import kg.nurtelecom.qa.ims.dto.request.RoleRequestDto;
import kg.nurtelecom.qa.ims.dto.response.RoleResponseDto;
import kg.nurtelecom.qa.ims.mapper.RoleMapper;
import kg.nurtelecom.qa.ims.model.Role;
import kg.nurtelecom.qa.ims.repository.RoleDao;
import kg.nurtelecom.qa.ims.service.RoleService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class RoleServiceImpl implements RoleService {


    private final RoleDao roleDao;

    public RoleServiceImpl(RoleDao roleDao) {
        this.roleDao = roleDao;
    }

    @Override
    public List<RoleResponseDto> find() {
        List<Role> roles = roleDao.findAll();
        return RoleMapper.toDtoList(roles);
    }

    @Override
    public RoleResponseDto findById(UUID id) {
        Role role = roleDao.findById(id)
                .orElseThrow(() -> new RuntimeException("Role not found with id: " + id));
        return RoleMapper.toDto(role);
    }

    @Override
    public RoleResponseDto save(RoleRequestDto roleDto) {
        Role role = RoleMapper.toEntity(roleDto);
        Role savedRole = roleDao.save(role);
        return RoleMapper.toDto(savedRole);
    }

    @Override
    public RoleResponseDto update(UUID id, RoleRequestDto roleDto) {
        Role existingRole = roleDao.findById(id)
                .orElseThrow(() -> new RuntimeException("Role not found with id: " + id));

        Role roleToUpdate = RoleMapper.toEntity(roleDto);
        roleToUpdate.setId(id);
        roleToUpdate.setCreatedAt(existingRole.getCreatedAt());

        Role updatedRole = roleDao.update(roleToUpdate);
        return RoleMapper.toDto(updatedRole);
    }

    @Override
    public void delete(UUID id) {
        roleDao.delete(id);
    }

}