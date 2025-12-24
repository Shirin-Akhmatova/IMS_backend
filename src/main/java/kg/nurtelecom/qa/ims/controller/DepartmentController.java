package kg.nurtelecom.qa.ims.controller;

import jakarta.validation.Valid;
import kg.nurtelecom.qa.ims.dto.request.DepartmentRequestDto;
import kg.nurtelecom.qa.ims.dto.response.ApiResponse;
import kg.nurtelecom.qa.ims.dto.response.DepartmentResponseDto;
import kg.nurtelecom.qa.ims.service.DepartmentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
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
@RequestMapping("/api/department")
public class DepartmentController {

    private final DepartmentService departmentService;

    public DepartmentController(DepartmentService departmentService){
        this.departmentService = departmentService;
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<DepartmentResponseDto>>> getAll(){
        return ResponseEntity.status(HttpStatus.OK)
                .body(new ApiResponse<>("Departments retrieved successfully", departmentService.getAll()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<DepartmentResponseDto>> getById(@PathVariable UUID id){
        return ResponseEntity.status(HttpStatus.OK).
                body(new ApiResponse<>("Department found", departmentService.getById(id)));

    }

    @PostMapping
    public ResponseEntity<ApiResponse<DepartmentResponseDto>> create(@Valid @RequestBody DepartmentRequestDto dto){
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new ApiResponse<>("Department created successfully", departmentService.create(dto)));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<DepartmentResponseDto>> update(@PathVariable UUID id, @RequestBody DepartmentRequestDto dto){
        return ResponseEntity.status(HttpStatus.OK)
                .body(new ApiResponse<>("Department updated successfully",  departmentService.update(id, dto)));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable UUID id){
        departmentService.delete(id);
        return ResponseEntity.status(HttpStatus.OK)
                .body(new ApiResponse<>("Department deleted successfully"));
    }
}
