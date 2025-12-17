package kg.nurtelecom.qa.ims.dto.request;

import java.util.UUID;

public record UserRequestDto(
        String firstName,
        String lastName,
        String username,
        String password,
        Boolean active,
        UUID roleId
) {}