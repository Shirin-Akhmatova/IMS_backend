package kg.nurtelecom.qa.ims.controller;


import jakarta.validation.Valid;
import kg.nurtelecom.qa.ims.dto.request.MakingPhoneCallRequestDto;
import kg.nurtelecom.qa.ims.dto.response.ApiResponse;
import kg.nurtelecom.qa.ims.dto.response.CandidateResponseDto;
import kg.nurtelecom.qa.ims.dto.response.MakingPhoneCallResponseDto;
import kg.nurtelecom.qa.ims.service.MakingPhoneCallService;
import kg.nurtelecom.qa.ims.service.impl.MakingPhoneCallServiceImpl;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/making-phone-calls")
public class MakingPhoneCallController {

    private final MakingPhoneCallService makingPhoneCallService;

    public MakingPhoneCallController(MakingPhoneCallServiceImpl makingPhoneCallServiceImpl) {
        this.makingPhoneCallService = makingPhoneCallServiceImpl;
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<MakingPhoneCallResponseDto>>> getAll() {
        return ResponseEntity.status(HttpStatus.OK)
                .body(new ApiResponse<>("Making Phone Calls get successfully", makingPhoneCallService.getAll()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<MakingPhoneCallResponseDto>> getById(@PathVariable UUID id) {
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(new ApiResponse<>("Making Phone Call get successfully", makingPhoneCallService.getById(id)));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<MakingPhoneCallResponseDto>> create(@Valid @RequestBody MakingPhoneCallRequestDto requestDto) {
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(new ApiResponse<>("Making Phone Call created successfully", makingPhoneCallService.create(requestDto)));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<MakingPhoneCallResponseDto>> update(
            @PathVariable UUID id,
            @Valid @RequestBody MakingPhoneCallRequestDto requestDto
    ) {
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(new ApiResponse<>("Making Phone Call updated successfully", makingPhoneCallService.update(id, requestDto) ));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteById(@PathVariable UUID id) {
        makingPhoneCallService.deleteById(id);
        return ResponseEntity.status(HttpStatus.OK)
                .body(new ApiResponse<>("Making Phone Call deleted successfully"));
    }

    @DeleteMapping
    public ResponseEntity<ApiResponse<Void>> deleteAll() {
        makingPhoneCallService.deleteAll();
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(new ApiResponse<>("All Making Phone Call deleted successfully"));
    }
}
