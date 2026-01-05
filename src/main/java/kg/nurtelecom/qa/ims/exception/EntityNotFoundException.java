package kg.nurtelecom.qa.ims.exception;

import java.util.UUID;

public class EntityNotFoundException extends RuntimeException {

    private final UUID id;

    public EntityNotFoundException(String message, UUID id) {
        super(message);
        this.id = id;
    }

    public UUID getId() {
        return id;
    }
}