package kg.nurtelecom.qa.ims.controller;

import jakarta.validation.Valid;
import kg.nurtelecom.qa.ims.dto.request.InternRoleRequestDto;
import kg.nurtelecom.qa.ims.dto.response.ApiResponse;
import kg.nurtelecom.qa.ims.dto.response.InternRoleResponseDto;
import kg.nurtelecom.qa.ims.service.InternRoleService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/intern-role")
public class InternRoleController {

    private static final Logger log = LoggerFactory.getLogger(InternRoleController.class);
    private final InternRoleService internRoleService;


    public InternRoleController(InternRoleService internRoleService) {
        this.internRoleService = internRoleService;
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<InternRoleResponseDto>>> getAll(){
        log.info("GET /api/intern-role - Fetching all intern roles");
        return ResponseEntity.status(HttpStatus.OK)
                .body(new ApiResponse<>("Intern roles retrieved successfully",internRoleService.getAll()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<InternRoleResponseDto>> getById(@PathVariable UUID id){
        log.info("GET /api/intern-role/{} - Fetching intern role by id", id);
        return ResponseEntity.status(HttpStatus.OK)
                .body(new ApiResponse<>("Intern role found", internRoleService.getById(id))) ;
    }

    @PostMapping
    public ResponseEntity<ApiResponse<InternRoleResponseDto>> create(@Valid @RequestBody InternRoleRequestDto dto){
        log.info("POST /api/intern-role - Creating new intern role: {}", dto.name());
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new ApiResponse<>("Intern role created successfully",internRoleService.create(dto))) ;
    }


    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<InternRoleResponseDto>> update(
            @PathVariable UUID id,
            @Valid @RequestBody InternRoleRequestDto dto){
        log.info("PUT /api/intern-role/{} - Updating intern role with new title: {}", id, dto.name());
        return ResponseEntity.status(HttpStatus.OK)
                .body(new ApiResponse<>("Intern role updated successfully",internRoleService.update(id, dto))) ;
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable UUID id){
        log.info("DELETE /api/intern-role/{} - Deleting intern role", id);
        internRoleService.delete(id);
        return ResponseEntity.status(HttpStatus.OK)
                .body(new ApiResponse<>("Intern role deleted successfully")) ;
    }
}
