package kg.nurtelecom.qa.ims.exception;

import com.fasterxml.jackson.annotation.JsonInclude;

import java.time.LocalDateTime;
import java.util.Map;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record ErrorResponse(
        int status,
        String message,
        LocalDateTime timestamp,
        String path,
        Map<String,String> validationErrors,
        String entityId

) {
    // Простая ошибка
    public ErrorResponse(int status, String message, String path) {
        this(
                status,
                message,
                LocalDateTime.now(),
                path,
                null,
                null
        );
    }

    // Ошибка с ID сущности
    public ErrorResponse(int status, String message, String path, String entityId) {
        this(
                status,
                message,
                LocalDateTime.now(),
                path,
                null,
                entityId
        );
    }

    // Ошибка валидации
    public ErrorResponse(int status, String message, String path, Map<String, String> validationErrors) {
        this(
                status,
                message,
                LocalDateTime.now(),
                path,
                validationErrors,
                null
        );
    }
}