package kg.nurtelecom.qa.ims.model;

import java.util.UUID;
import java.time.LocalDateTime;

public class MakingPhoneCall {
    private UUID id;
    private int callCount;
    private String note;
    private boolean isDeleted;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private UUID candidateId;
    private UUID selectionTestId;
    private UUID callStatusId;
}
