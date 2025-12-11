//package kg.nurtelecom.qa.ims.controller;
//
//import kg.nurtelecom.qa.ims.dto.response.RoleResponse;
//import kg.nurtelecom.qa.ims.model.Role;
//import kg.nurtelecom.qa.ims.service.RoleService;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.List;
//import java.util.stream.Collectors;
//
//@RestController
//@RequestMapping("/api/roles")
//public class RoleController {
//
//    private final RoleService roleService;
//
//    public RoleController(RoleService roleService) {
//        this.roleService = roleService;
//    }
//
//    @GetMapping
//    public ResponseEntity<List<RoleResponse>> getAllRoles() {
//        List<RoleResponse> roles = roleService.findAll().stream()
//                .map(role -> new RoleResponse(role.getId(), role.getName()))
//                .collect(Collectors.toList());
//        return ResponseEntity.ok(roles);
//    }
//
//    @GetMapping("/{id}")
//    public ResponseEntity<RoleResponse> getRoleById(@PathVariable Long id) {
//        return roleService.findById(id)
//                .map(role -> new RoleResponse(role.getId(), role.getName()))
//                .map(ResponseEntity::ok)
//                .orElse(ResponseEntity.notFound().build());
//    }
//
//    @PostMapping
//    public ResponseEntity<RoleResponse> createRole(@RequestBody Role role) {
//        Role saved = roleService.create(role);
//        RoleResponse response = new RoleResponse(saved.getId(), saved.getName());
//        return ResponseEntity.status(201).body(response);
//    }
//
//    @PutMapping("/{id}")
//    public ResponseEntity<RoleResponse> updateRole(@PathVariable Long id, @RequestBody Role role) {
//        Role updated = roleService.update(id, role);
//        RoleResponse response = new RoleResponse(updated.getId(), updated.getName());
//        return ResponseEntity.ok(response);
//    }
//
//    @DeleteMapping("/{id}")
//    public ResponseEntity<Void> deleteRole(@PathVariable Long id) {
//        roleService.delete(id);
//        return ResponseEntity.noContent().build();
//    }
//}
