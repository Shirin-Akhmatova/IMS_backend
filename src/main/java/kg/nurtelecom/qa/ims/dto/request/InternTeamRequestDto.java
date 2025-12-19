package kg.nurtelecom.qa.ims.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record InternTeamRequestDto(
        @NotBlank(message = "Название команды обязательно")
        @Size(min = 2, max = 100)
        String name
) {
}
