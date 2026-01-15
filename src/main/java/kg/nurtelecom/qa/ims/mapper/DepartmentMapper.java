package kg.nurtelecom.qa.ims.mapper;

import kg.nurtelecom.qa.ims.dto.request.DepartmentRequestDto;
import kg.nurtelecom.qa.ims.dto.response.DepartmentResponseDto;
import kg.nurtelecom.qa.ims.model.Department;

import java.util.ArrayList;
import java.util.List;

public class DepartmentMapper {


    public static Department toEntity(DepartmentRequestDto request) {

        Department department = new Department();
        department.setDepartmentTitle(request.departmentTitle());
        department.setDeleted(false);
        return department;
    }


    public static DepartmentResponseDto toDto(Department department) {

        if (department == null) {
            return null;
        }

        return new DepartmentResponseDto(
                department.getId(),
                department.getDepartmentTitle(),
                department.getCreatedAt(),
                department.getUpdatedAt()
        );
    }

    public static List<DepartmentResponseDto> toDtoList(List<Department> departments){

        List<DepartmentResponseDto> dtoList = new ArrayList<>();

        for(Department department : departments){
            dtoList.add(toDto(department));
        }
        return  dtoList;
    }

    public static void updateEntityFromRequest(Department department, DepartmentRequestDto dto) {

        if (dto.departmentTitle() != null) {
            department.setDepartmentTitle(dto.departmentTitle());
        }
    }
}

