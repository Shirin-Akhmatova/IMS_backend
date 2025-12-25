package kg.nurtelecom.qa.ims.controller;

import jakarta.validation.Valid;
import kg.nurtelecom.qa.ims.dto.request.UserRequestDto;
import kg.nurtelecom.qa.ims.dto.response.ApiResponse;
import kg.nurtelecom.qa.ims.dto.response.UserResponseDto;
import kg.nurtelecom.qa.ims.service.UserService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private static final Logger log = LoggerFactory.getLogger(UserController.class);
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<UserResponseDto>>> getAll() {
        log.info("[UserController] action=getAll - start");
        List<UserResponseDto> users = userService.find();
        log.info("[UserController] action=getAll - success, count={}", users.size());
        return ResponseEntity.status(HttpStatus.OK)
                .body(new ApiResponse<>(
                        "Users retrieved successfully",
                        users
                ));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<UserResponseDto>> getById(@PathVariable UUID id) {
        log.info("[UserController] action=getById - start, id={}", id);
        UserResponseDto user = userService.findById(id);
        log.info("[UserController] action=getById - success, id={}", id);
        return ResponseEntity.status(HttpStatus.OK)
                .body(new ApiResponse<>(
                        "User found successfully",
                        user
                ));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<UserResponseDto>> create(
            @Valid @RequestBody UserRequestDto userDto) {
        log.info("[UserController] action=create - start, username={}", userDto.username());

        UserResponseDto createdUser = userService.save(userDto);

        log.info("[UserController] action=create - success, id={}, username={}",
                createdUser.id(), createdUser.username());
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new ApiResponse<>(
                        "User created successfully",
                        createdUser
                ));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<UserResponseDto>> update(
            @PathVariable UUID id,
            @Valid @RequestBody UserRequestDto userDto) {
        log.info("[UserController] action=update - start, id={}", id);

        UserResponseDto updatedUser = userService.update(id, userDto);

        log.info("[UserController] action=update - success, id={}", id);
        return ResponseEntity.status(HttpStatus.OK)
                .body(new ApiResponse<>(
                        "User updated successfully",
                        updatedUser
                ));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable UUID id) {
        log.info("[UserController] action=delete - start, id={}", id);

        userService.delete(id);

        log.info("[UserController] action=delete - success, id={}", id);
        return ResponseEntity.status(HttpStatus.OK)
                .body(new ApiResponse<>(
                        "User deleted successfully"
                ));
    }
}