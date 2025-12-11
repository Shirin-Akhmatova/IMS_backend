//package kg.nurtelecom.qa.ims.controller;
//
//import kg.nurtelecom.qa.ims.dto.request.CreateUserRequest;
//import kg.nurtelecom.qa.ims.dto.response.UserResponse;
//import kg.nurtelecom.qa.ims.dto.response.RoleResponse;
//import kg.nurtelecom.qa.ims.mapper.UserMapper;
//import kg.nurtelecom.qa.ims.model.User;
//import kg.nurtelecom.qa.ims.service.UserService;
//import kg.nurtelecom.qa.ims.service.RoleService;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.*;
//
//@RestController
//@RequestMapping("/api/users")
//public class UserController {
//
//    private final UserService userService;
//    private final RoleService roleService;
//
//    public UserController(UserService userService, RoleService roleService) {
//        this.userService = userService;
//        this.roleService = roleService;
//    }
//
//    @PostMapping
//    public ResponseEntity<UserResponse> createUser(@RequestBody CreateUserRequest request) {
//        User user = UserMapper.toModel(request);
//        User saved = userService.create(user);
//
//        RoleResponse roleResponse = null;
//        if (saved.getRoleId() != null) {
//            roleResponse = roleService.findById(saved.getRoleId())
//                    .map(role -> new RoleResponse(role.getId(), role.getName()))
//                    .orElse(null);
//        }
//
//        UserResponse response = UserMapper.toResponse(saved, roleResponse);
//        return ResponseEntity.status(201).body(response);
//    }
//
//    @GetMapping("/{id}")
//    public ResponseEntity<UserResponse> getUserById(@PathVariable Long id) {
//        return userService.findById(id)
//                .map(user -> {
//                    RoleResponse roleResponse = null;
//                    if (user.getRoleId() != null) {
//                        roleResponse = roleService.findById(user.getRoleId())
//                                .map(role -> new RoleResponse(role.getId(), role.getName()))
//                                .orElse(null);
//                    }
//                    return UserMapper.toResponse(user, roleResponse);
//                })
//                .map(ResponseEntity::ok)
//                .orElse(ResponseEntity.notFound().build());
//    }
//
//}
