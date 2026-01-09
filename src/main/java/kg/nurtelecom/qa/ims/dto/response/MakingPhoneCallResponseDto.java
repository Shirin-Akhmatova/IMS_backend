package kg.nurtelecom.qa.ims.dto.response;

import java.time.LocalDateTime;
import java.util.UUID;

public record MakingPhoneCallResponseDto(
        UUID id,
        Integer callCount,
        String note,
        LocalDateTime createdAt,
        LocalDateTime updatedAt,
        CandidateResponseDto candidate,
        SelectionTestResponseDto selectionTest,
        CallStatusResponseDto callStatus
) {
}
