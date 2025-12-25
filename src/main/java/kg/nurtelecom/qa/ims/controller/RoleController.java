package kg.nurtelecom.qa.ims.controller;

import jakarta.validation.Valid;
import kg.nurtelecom.qa.ims.dto.request.RoleRequestDto;
import kg.nurtelecom.qa.ims.dto.response.ApiResponse;
import kg.nurtelecom.qa.ims.dto.response.RoleResponseDto;
import kg.nurtelecom.qa.ims.service.RoleService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/roles")
public class RoleController {

    private static final Logger log = LoggerFactory.getLogger(RoleController.class);
    private final RoleService roleService;

    public RoleController(RoleService roleService) {
        this.roleService = roleService;
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<RoleResponseDto>>> getAll() {
        log.info("[RoleController] action=getAll - start");
        List<RoleResponseDto> roles = roleService.find();
        log.info("[RoleController] action=getAll - success, count={}", roles.size());
        return ResponseEntity.status(HttpStatus.OK)
                .body(new ApiResponse<>(
                        "Roles retrieved successfully",
                        roles
                ));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<RoleResponseDto>> getById(@PathVariable UUID id) {
        log.info("[RoleController] action=getById - start, id={}", id);
        RoleResponseDto role = roleService.findById(id);
        log.info("[RoleController] action=getById - success, id={}", id);
        return ResponseEntity.status(HttpStatus.OK)
                .body(new ApiResponse<>(
                        "Role found successfully",
                        role
                ));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<RoleResponseDto>> create(
            @Valid @RequestBody RoleRequestDto roleDto) {
        log.info("[RoleController] action=create - start, roleName={}", roleDto.roleName());
        RoleResponseDto createdRole = roleService.save(roleDto);
        log.info("[RoleController] action=create - success, id={}, roleName={}",
                createdRole.id(), createdRole.roleName());
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new ApiResponse<>(
                        "Role created successfully",
                        createdRole
                ));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<RoleResponseDto>> update(
            @PathVariable UUID id,
            @Valid @RequestBody RoleRequestDto roleDto) {
        log.info("[RoleController] action=update - start, id={}", id);
        RoleResponseDto updatedRole = roleService.update(id, roleDto);
        log.info("[RoleController] action=update - success, id={}", id);
        return ResponseEntity.status(HttpStatus.OK)
                .body(new ApiResponse<>(
                        "Role updated successfully",
                        updatedRole
                ));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable UUID id) {
        log.info("[RoleController] action=delete - start, id={}", id);

        roleService.delete(id);

        log.info("[RoleController] action=delete - success, id={}", id);
        return ResponseEntity.status(HttpStatus.OK)
                .body(new ApiResponse<>(
                        "Role deleted successfully"
                ));
    }
}