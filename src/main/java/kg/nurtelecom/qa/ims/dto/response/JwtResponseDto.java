package kg.nurtelecom.qa.ims.dto.response;

public record JwtResponseDto(
   String token,
   String type,
   String username,
   String role
) {}
