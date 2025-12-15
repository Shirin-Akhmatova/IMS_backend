package kg.nurtelecom.qa.ims.controller;

import kg.nurtelecom.qa.ims.dto.request.InternRoleRequestDto;
import kg.nurtelecom.qa.ims.dto.response.InternRoleResponseDto;
import kg.nurtelecom.qa.ims.model.InternRole;
import kg.nurtelecom.qa.ims.service.InternRoleService;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/intern-role")
public class InternRoleController {

    private final InternRoleService internRoleService;


    public InternRoleController(InternRoleService internRoleService) {
        this.internRoleService = internRoleService;
    }

    @PostMapping
    public InternRoleResponseDto createInternRole(@RequestBody InternRoleRequestDto dto){
        return internRoleService.createInternRole(dto);
    }

    @GetMapping("/{id}")
    public  InternRoleResponseDto getById(@PathVariable Long id){
        return  internRoleService.getById(id);
    }

    @GetMapping
    public List<InternRoleResponseDto> getAllInternRoles(){
        return internRoleService.getAllInternRoles();
    }

    @PutMapping("/{id}")
    public InternRoleResponseDto updateInternRole(
            @PathVariable Long id,
            @RequestBody InternRoleRequestDto dto){
        return internRoleService.updateInternRole(id, dto);
    }

    @DeleteMapping("/{id}")
    public void deleteInternRole(@PathVariable Long id){
        internRoleService.deleteInternRole(id);
    }
}
