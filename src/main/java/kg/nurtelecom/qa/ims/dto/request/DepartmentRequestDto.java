package kg.nurtelecom.qa.ims.dto.request;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record DepartmentRequestDto(
        @NotBlank(message = "Department title is required")
        @Size(min = 2, max = 100, message = "Department title must be between 2 and 100 characters")
        String departmentTitle
) { }
