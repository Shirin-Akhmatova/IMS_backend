package kg.nurtelecom.qa.ims.security;

import kg.nurtelecom.qa.ims.dto.request.LoginRequestDto;
import kg.nurtelecom.qa.ims.dto.response.JwtResponseDto;
import kg.nurtelecom.qa.ims.dto.response.RoleResponseDto;
import kg.nurtelecom.qa.ims.model.User;
import kg.nurtelecom.qa.ims.repository.UserDao;
import kg.nurtelecom.qa.ims.service.RoleService;
import io.jsonwebtoken.Jwts;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.util.Date;

@Service
public class AuthService {

    private final UserDao userDao;
    private final RoleService roleService;
    private final PasswordEncoder passwordEncoder;
    private final SecretKey jwtSecretKey;
    private final long jwtExpiration;

    public AuthService(UserDao userDao, RoleService roleService, PasswordEncoder passwordEncoder,
                       SecretKey jwtSecretKey,
                       @Value("${jwt.expiration:86400000}") long jwtExpiration) {
        this.userDao = userDao;
        this.roleService = roleService;
        this.passwordEncoder = passwordEncoder;
        this.jwtSecretKey = jwtSecretKey;
        this.jwtExpiration = jwtExpiration;
    }

    public JwtResponseDto authenticate(LoginRequestDto loginDto) {
        User user = userDao.findByUsername(loginDto.username())
                .orElseThrow(() -> new RuntimeException("User not found with username: " + loginDto.username()));

        if (!passwordEncoder.matches(loginDto.password(), user.getPassword())) {
            throw new RuntimeException("Invalid password");
        }

        if (!user.isActive()) {
            throw new RuntimeException("User is inactive");
        }

        String jwtToken = generateJwtToken(user);
        RoleResponseDto role = roleService.findById(user.getRole().getId());

        return new JwtResponseDto(
                jwtToken,
                "Bearer",
                user.getUsername(),
                role.name()
        );
    }

    private String generateJwtToken(User user) {
        return Jwts.builder()
                .setSubject(user.getUsername())
                .claim("userId", user.getId().toString())
                .claim("role", roleService.findById(user.getRole().getId()).name())
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + jwtExpiration))
                .signWith(jwtSecretKey)
                .compact();
    }
}