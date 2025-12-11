package kg.nurtelecom.qa.ims.controller;

import kg.nurtelecom.qa.ims.dto.request.DepartmentRequestDto;
import kg.nurtelecom.qa.ims.dto.response.DepartmentResponseDto;
import kg.nurtelecom.qa.ims.service.DepartmentService;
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
@RequestMapping("/api/department")
public class DepartmentController {

    private final DepartmentService departmentService;

    public DepartmentController(DepartmentService departmentService){
        this.departmentService = departmentService;
    }


    @PostMapping("/create")
    public DepartmentResponseDto createDepartment(@RequestBody DepartmentRequestDto dto){
        return departmentService.createDepartment(dto);
    }

    @GetMapping("/{id}")
    public DepartmentResponseDto getDepartmentById(@PathVariable Long id){
        return departmentService.getDepartmentById(id);

    }

    @GetMapping("/all")
    List<DepartmentResponseDto> getAllDepartments(){
        return departmentService.getAllDepartments();
    }

    @PutMapping("/update/{id}")
    public DepartmentResponseDto updateDepartment(@PathVariable Long id, @RequestBody DepartmentRequestDto dto){
        return departmentService.updateDepartment(id, dto);
    }

    @DeleteMapping("/delete/{id}")
    public void deleteDepartment(@PathVariable Long id){
        departmentService.deleteDepartment(id);
    }
}
