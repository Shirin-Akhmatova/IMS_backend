package kg.nurtelecom.qa.ims.controller;

import jakarta.validation.Valid;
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
import java.util.UUID;

@RestController
@RequestMapping("/api/intern-role")
public class InternRoleController {

    private final InternRoleService internRoleService;


    public InternRoleController(InternRoleService internRoleService) {
        this.internRoleService = internRoleService;
    }

    @GetMapping
    public List<InternRoleResponseDto> getAll(){
        return internRoleService.getAll();
    }


    @GetMapping("/{id}")
    public  InternRoleResponseDto getById(@PathVariable UUID id){
        return  internRoleService.getById(id);
    }


    @PostMapping
    public InternRoleResponseDto create(@Valid @RequestBody InternRoleRequestDto dto){
        return internRoleService.create(dto);
    }


    @PutMapping("/{id}")
    public InternRoleResponseDto update(
            @PathVariable UUID id,
            @Valid @RequestBody InternRoleRequestDto dto){
        return internRoleService.update(id, dto);
    }


    @DeleteMapping("/{id}")
    public void delete(@PathVariable UUID id){
        internRoleService.delete(id);
    }
}
