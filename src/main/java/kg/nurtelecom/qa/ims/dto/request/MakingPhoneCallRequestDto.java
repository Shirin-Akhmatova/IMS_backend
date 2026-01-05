package kg.nurtelecom.qa.ims.dto.request;

import java.time.LocalDateTime;
import java.util.UUID;

public record MakingPhoneCallRequestDto(
    Integer callCount,
    String note,
    UUID candidateId,
    UUID selectionTestId,
    UUID callStatusId
) {}
