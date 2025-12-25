package kg.nurtelecom.qa.ims.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record RoleRequestDto(
        @NotBlank(message = "Role name is required")
        @Size(min = 2, max = 50, message = "Role name must be between 2 and 50 characters")
        @Pattern(regexp = "^[A-Z_]+$", message = "Role name must contain only uppercase letters and underscores")
        String roleName
) {}