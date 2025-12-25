package kg.nurtelecom.qa.ims.controller;

import jakarta.validation.Valid;
import kg.nurtelecom.qa.ims.dto.request.AppointmentInterviewRequestDto;
import kg.nurtelecom.qa.ims.dto.response.ApiResponse;
import kg.nurtelecom.qa.ims.dto.response.AppointmentInterviewResponseDto;
import kg.nurtelecom.qa.ims.service.AppointmentInterviewService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/appointment-interviews")
public class AppointmentInterviewController {

    private final AppointmentInterviewService appointmentInterviewService;

    public AppointmentInterviewController(AppointmentInterviewService appointmentInterviewService) {
        this.appointmentInterviewService = appointmentInterviewService;
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<AppointmentInterviewResponseDto>>> getAll() {
        return ResponseEntity.status(HttpStatus.OK)
                .body(new ApiResponse<>("Appointment interviews retrieved successfully",
                        appointmentInterviewService.getAll()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<AppointmentInterviewResponseDto>> getById(@PathVariable UUID id) {
        return ResponseEntity.status(HttpStatus.OK)
                .body(new ApiResponse<>("Appointment interview found",
                        appointmentInterviewService.getById(id)));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<AppointmentInterviewResponseDto>> create(
            @Valid @RequestBody AppointmentInterviewRequestDto dto
    ) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new ApiResponse<>("Appointment interview created successfully",
                        appointmentInterviewService.create(dto)));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<AppointmentInterviewResponseDto>> update(
            @PathVariable UUID id,
            @Valid @RequestBody AppointmentInterviewRequestDto dto
    ) {
        return ResponseEntity.status(HttpStatus.OK)
                .body(new ApiResponse<>("Appointment interview updated successfully",
                        appointmentInterviewService.update(id, dto)));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable UUID id) {
        appointmentInterviewService.delete(id);
        return ResponseEntity.status(HttpStatus.OK)
                .body(new ApiResponse<>("Appointment interview deleted successfully"));
    }
}
