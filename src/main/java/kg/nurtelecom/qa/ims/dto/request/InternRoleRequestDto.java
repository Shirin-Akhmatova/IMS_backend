package kg.nurtelecom.qa.ims.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record InternRoleRequestDto(
        @NotBlank(message = "Intern role name is required")
        @Size(min = 2, max = 100, message = "Intern role name must be between 2 and 100 characters")
        String name
) {
}
