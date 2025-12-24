package kg.nurtelecom.qa.ims.exception;

import kg.nurtelecom.qa.ims.dto.response.ApiResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(EntityNotFoundException.class)
    public ResponseEntity<ApiResponse<ErrorResponse>> handleNotFound(EntityNotFoundException ex) {
        ErrorResponse errorDetails = new ErrorResponse(
                ex.getMessage() + (ex.getId() != null ? " " + ex.getId() : ""),
                LocalDateTime.now()
        );
        ApiResponse<ErrorResponse> response = new ApiResponse<>(
                "Resource not found",
                errorDetails
        );
        return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
    }


    @ExceptionHandler(AlreadyExistsException.class)
    public ResponseEntity<ErrorResponse> handleConflict(AlreadyExistsException ex) {
        ErrorResponse error = new ErrorResponse(
                ex.getMessage(),
                LocalDateTime.now()
        );
        return new ResponseEntity<>(error, HttpStatus.CONFLICT);
    }
}