package kg.nurtelecom.qa.ims.dto.response;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonInclude;
import java.time.LocalDateTime;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record ApiResponse<T>(
        String message,
        T data,
        @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
        LocalDateTime timestamp
) {
    public ApiResponse(String message, T data) {
        this(message, data, LocalDateTime.now());
    }

    public ApiResponse() {
        this("Success", null, LocalDateTime.now());
    }

    public ApiResponse(String message) {
        this(message, null, LocalDateTime.now());
    }
}