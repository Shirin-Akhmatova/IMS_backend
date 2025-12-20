package kg.nurtelecom.qa.ims.exception;

import java.util.UUID;

public class EntityNotFoundException extends RuntimeException {
    public EntityNotFoundException(String message, UUID id) {
        super(message);
    }
}
