//package kg.nurtelecom.qa.ims.service;
//
//import kg.nurtelecom.qa.ims.model.Role;
//import kg.nurtelecom.qa.ims.repository.RoleRepository;
//import org.springframework.stereotype.Service;
//
//import java.util.List;
//import java.util.Optional;
//
//@Service
//public class RoleService {
//
//    private final RoleRepository roleRepository;
//
//    public RoleService(RoleRepository roleRepository) {
//        this.roleRepository = roleRepository;
//    }
//
//    public List<Role> findAll() {
//        return roleRepository.findAll();
//    }
//
//    public Optional<Role> findById(Long id) {
//        return roleRepository.findById(id);
//    }
//
//    public Role create(Role role) {
//        return roleRepository.insert(role);
//    }
//
//    public Role update(Long id, Role role) {
//        return roleRepository.update(id, role);
//    }
//
//    public void delete(Long id) {
//        roleRepository.softDelete(id);
//    }
//}