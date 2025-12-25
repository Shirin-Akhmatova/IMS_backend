package kg.nurtelecom.qa.ims.repository;

import kg.nurtelecom.qa.ims.model.Role;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface RoleDao {
    List<Role> findAll();
    Optional<Role> findById(UUID id);
    Role save(Role role);
    Role update(Role role);
    void delete(UUID id);
    boolean existsById(UUID id);
    boolean existsByRoleName(String roleName);
    boolean existsByRoleNameAndIdNot(String roleName, UUID excludeId);
}