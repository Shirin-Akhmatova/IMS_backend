package kg.nurtelecom.qa.ims.dto.request;

import jakarta.validation.constraints.NotNull;

import java.util.UUID;

public record InternCreateRequestDto(

        @NotNull(message = "candidateId is required")
        UUID candidateId,

        @NotNull(message = "teamId is required")
        UUID teamId,

        @NotNull(message = "departmentId is required")
        UUID departmentId
) {}
