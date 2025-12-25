package kg.nurtelecom.qa.ims.service.impl;

import kg.nurtelecom.qa.ims.dto.request.RoleRequestDto;
import kg.nurtelecom.qa.ims.dto.response.RoleResponseDto;
import kg.nurtelecom.qa.ims.exception.AlreadyExistsException;
import kg.nurtelecom.qa.ims.mapper.RoleMapper;
import kg.nurtelecom.qa.ims.model.Role;
import kg.nurtelecom.qa.ims.repository.RoleDao;
import kg.nurtelecom.qa.ims.service.RoleService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class RoleServiceImpl implements RoleService {

    private static final Logger log = LoggerFactory.getLogger(RoleServiceImpl.class);
    private final RoleDao roleDao;

    public RoleServiceImpl(RoleDao roleDao) {
        this.roleDao = roleDao;
    }

    @Override
    public List<RoleResponseDto> find() {
        log.info("[RoleService] action=getAll - start");
        List<Role> roles = roleDao.findAll();
        log.info("[RoleService] action=getAll - success, count={}", roles.size());
        return RoleMapper.toDtoList(roles);
    }

    @Override
    public RoleResponseDto findById(UUID id) {
        log.info("[RoleService] action=getById - start, id={}", id);
        Role role = roleDao.findById(id)
                .orElseThrow(() -> {
                    log.warn("[RoleService] action=getById - not_found, id={}", id);
                    return new RuntimeException("Role not found with id: " + id);
                });
        log.info("[RoleService] action=getById - success, id={}", id);
        return RoleMapper.toDto(role);
    }

    @Override
    public RoleResponseDto save(RoleRequestDto roleDto) {
        log.info("[RoleService] action=create - start, name={}", roleDto.roleName());
        if (roleDao.existsByRoleName(roleDto.roleName())) {
            log.warn("[RoleService] action=create - roleName already exists, roleName={}",
                    roleDto.roleName());
            throw new AlreadyExistsException(roleDto.roleName());
        }
        Role role = RoleMapper.toEntity(roleDto);
        Role savedRole = roleDao.save(role);
        log.info("[RoleService] action=create - success, id={}, name={}",
                role.getRoleName(), role.getCreatedAt());
        return RoleMapper.toDto(savedRole);
    }

    @Override
    public RoleResponseDto update(UUID id, RoleRequestDto roleDto) {
        log.info("[RoleService] action=update - start, id={}", id);
        Role existingRole = roleDao.findById(id)
                .orElseThrow(() -> {
                    log.warn("[RoleService] action=update - not_found, id={}", id);
                    return new RuntimeException("Role not found with id: " + id);
                });
        if (roleDto.roleName() != null && !roleDto.roleName().equals(existingRole.getRoleName())) {
            if (roleDao.existsByRoleNameAndIdNot(roleDto.roleName(), id)) {
                log.warn("[RoleService] action=update - roleName already exists, roleName={}, id={}",
                        roleDto.roleName(), id);
                throw new AlreadyExistsException(roleDto.roleName());
            }
        }
        Role roleToUpdate = RoleMapper.toEntity(roleDto);
        roleToUpdate.setId(id);
        roleToUpdate.setCreatedAt(existingRole.getCreatedAt());
        Role updatedRole = roleDao.update(roleToUpdate);
        log.info("[RoleService] action=update - success, id={}", id);
        return RoleMapper.toDto(updatedRole);
    }

    @Override
    public void delete(UUID id) {
        log.info("[RoleService] action=delete - start, id={}", id);
        roleDao.delete(id);
        log.info("[RoleService] action=delete - success, id={}", id);
    }

}