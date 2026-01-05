package kg.nurtelecom.qa.ims.dto.request;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDateTime;

public record CallStatusRequestDto(
        @NotNull
        @Size(min = 1, max = 50)
        String name
) {
}
