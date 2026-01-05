package kg.nurtelecom.qa.ims.dto.request;

import jakarta.validation.constraints.NotNull;

import java.util.UUID;

public record InternTeamHistoryRequestDto(

        @NotNull(message = "internId обязателен")
        UUID internId,

        @NotNull(message = "teamId обязателен")
        UUID teamId

) {
}
