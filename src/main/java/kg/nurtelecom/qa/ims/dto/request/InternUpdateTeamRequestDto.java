package kg.nurtelecom.qa.ims.dto.request;

import jakarta.validation.constraints.NotNull;
import java.util.UUID;

public record InternUpdateTeamRequestDto(
        @NotNull UUID teamId
) {}
