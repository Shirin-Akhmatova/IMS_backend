package kg.nurtelecom.qa.ims.controller;


import jakarta.validation.Valid;
import kg.nurtelecom.qa.ims.dto.request.CallStatusRequestDto;
import kg.nurtelecom.qa.ims.dto.response.ApiResponse;
import kg.nurtelecom.qa.ims.dto.response.CallStatusResponseDto;
import kg.nurtelecom.qa.ims.service.CallStatusService;
import kg.nurtelecom.qa.ims.service.impl.CallStatusServiceImpl;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/call-statuses")
public class CallStatusController {

    private final CallStatusService callStatusService;

    public CallStatusController(CallStatusServiceImpl callStatusServiceImpl) {
        this.callStatusService = callStatusServiceImpl;
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<CallStatusResponseDto>>> getAll() {
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(new ApiResponse<>("Call statuses get successfully", callStatusService.getAll()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<CallStatusResponseDto>> getById(@PathVariable UUID id) {
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(new ApiResponse<>("Call status get successfully", callStatusService.getById(id)));

    }

    @PostMapping
    public ResponseEntity<ApiResponse<CallStatusResponseDto>> create(@Valid @RequestBody CallStatusRequestDto callStatusRequestDto) {
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(new ApiResponse("Call status created successfully", callStatusService.create(callStatusRequestDto)));

    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<CallStatusResponseDto>> update(@PathVariable UUID id, @Valid @RequestBody CallStatusRequestDto callStatusRequestDto) {
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(new ApiResponse<>("Call status updated successfully", callStatusService.update(id, callStatusRequestDto)));

    }

    @DeleteMapping
    public ResponseEntity<ApiResponse<Void>> deleteAll() {
        callStatusService.deleteAll();
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(new ApiResponse<>("All call statuses deleted successfully"));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteById(@PathVariable UUID id) {
        callStatusService.deleteById(id);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(new ApiResponse<>("Call status deleted successfully"));
    }

}
