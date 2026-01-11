package kg.nurtelecom.qa.ims.controller;

import kg.nurtelecom.qa.ims.dto.request.LoginRequestDto;
import kg.nurtelecom.qa.ims.dto.response.ApiResponse;
import kg.nurtelecom.qa.ims.dto.response.JwtResponseDto;
import kg.nurtelecom.qa.ims.security.AuthService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/login")
    public ResponseEntity<ApiResponse<JwtResponseDto>> login(@RequestBody LoginRequestDto loginDto) {
        JwtResponseDto response = authService.authenticate(loginDto);
        return ResponseEntity.ok(new ApiResponse<>("Login successful", response));
    }
}
