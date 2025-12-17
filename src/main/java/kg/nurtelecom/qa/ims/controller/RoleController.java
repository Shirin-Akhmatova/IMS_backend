package kg.nurtelecom.qa.ims.controller;

import kg.nurtelecom.qa.ims.dto.request.RoleRequestDto;
import kg.nurtelecom.qa.ims.dto.response.RoleResponseDto;
import kg.nurtelecom.qa.ims.service.RoleService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/roles")
public class RoleController {

    private final RoleService roleService;

    public RoleController(RoleService roleService) {
        this.roleService = roleService;
    }

    @GetMapping
    public List<RoleResponseDto> get() {
        return roleService.find();
    }

    @GetMapping("/{id}")
    public RoleResponseDto getById(@PathVariable UUID id) {
        return roleService.findById(id);
    }

    @PostMapping
    public RoleResponseDto create(@RequestBody RoleRequestDto roleDto) {
        return roleService.save(roleDto);
    }

    @PutMapping("/{id}")
    public RoleResponseDto update(@PathVariable UUID id, @RequestBody RoleRequestDto roleDto) {
        return roleService.update(id, roleDto);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable UUID id) {
        roleService.delete(id);
    }
}