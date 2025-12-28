package kg.nurtelecom.qa.ims.controller;

import jakarta.validation.Valid;
import kg.nurtelecom.qa.ims.dto.request.InternRoleRequestDto;
import kg.nurtelecom.qa.ims.dto.response.ApiResponse;
import kg.nurtelecom.qa.ims.dto.response.InternRoleResponseDto;
import kg.nurtelecom.qa.ims.model.InternRole;
import kg.nurtelecom.qa.ims.service.InternRoleService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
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
    public ResponseEntity<ApiResponse<List<InternRoleResponseDto>>> getAll(){
        return ResponseEntity.status(HttpStatus.OK)
                .body(new ApiResponse<>("Intern roles retrieved successfully",internRoleService.getAll()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<InternRoleResponseDto>> getById(@PathVariable UUID id){
        return ResponseEntity.status(HttpStatus.OK)
                .body(new ApiResponse<>("Intern role found", internRoleService.getById(id))) ;
    }

    @PostMapping
    public ResponseEntity<ApiResponse<InternRoleResponseDto>> create(@Valid @RequestBody InternRoleRequestDto dto){
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new ApiResponse<>("Department created successfully",internRoleService.create(dto))) ;
    }


    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<InternRoleResponseDto>> update(
            @PathVariable UUID id,
            @Valid @RequestBody InternRoleRequestDto dto){
        return ResponseEntity.status(HttpStatus.OK)
                .body(new ApiResponse<>("Department updated successfully",internRoleService.update(id, dto))) ;
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable UUID id){
        internRoleService.delete(id);
        return ResponseEntity.status(HttpStatus.OK)
                .body(new ApiResponse<>("Department deleted successfully")) ;
    }
}
