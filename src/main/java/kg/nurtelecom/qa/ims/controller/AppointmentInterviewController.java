package kg.nurtelecom.qa.ims.controller;

import jakarta.validation.Valid;
import kg.nurtelecom.qa.ims.dto.request.AppointmentInterviewRequestDto;
import kg.nurtelecom.qa.ims.dto.response.ApiResponse;
import kg.nurtelecom.qa.ims.dto.response.AppointmentInterviewResponseDto;
import kg.nurtelecom.qa.ims.service.AppointmentInterviewService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/appointment-interviews")
public class AppointmentInterviewController {

    private static final Logger log = LoggerFactory.getLogger(AppointmentInterviewController.class);

    private final AppointmentInterviewService appointmentInterviewService;

    public AppointmentInterviewController(AppointmentInterviewService appointmentInterviewService) {
        this.appointmentInterviewService = appointmentInterviewService;
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<AppointmentInterviewResponseDto>>> getAll() {
        log.info("[AppointmentInterviewController] action=getAll - start");
        List<AppointmentInterviewResponseDto> result = appointmentInterviewService.getAll();
        log.info("[AppointmentInterviewController] action=getAll - success, count={}", result.size());
        return ResponseEntity.status(HttpStatus.OK)
                .body(new ApiResponse<>("Appointment interviews retrieved successfully", result));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<AppointmentInterviewResponseDto>> getById(@PathVariable UUID id) {
        log.info("[AppointmentInterviewController] action=getById - start, id={}", id);
        AppointmentInterviewResponseDto result = appointmentInterviewService.getById(id);
        log.info("[AppointmentInterviewController] action=getById - success, id={}", id);
        return ResponseEntity.status(HttpStatus.OK)
                .body(new ApiResponse<>("Appointment interview found", result));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<AppointmentInterviewResponseDto>> create(@Valid @RequestBody AppointmentInterviewRequestDto dto) {
        log.info("[AppointmentInterviewController] action=create - start, candidateId={}, numberId={}",
                dto.candidateId(), dto.numberId());
        AppointmentInterviewResponseDto result = appointmentInterviewService.create(dto);
        log.info("[AppointmentInterviewController] action=create - success, id={}", result.id());
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new ApiResponse<>("Appointment interview created successfully", result));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<AppointmentInterviewResponseDto>> update(
            @PathVariable UUID id,
            @Valid @RequestBody AppointmentInterviewRequestDto dto
    ) {
        log.info("[AppointmentInterviewController] action=update - start, id={}", id);
        AppointmentInterviewResponseDto result = appointmentInterviewService.update(id, dto);
        log.info("[AppointmentInterviewController] action=update - success, id={}", id);
        return ResponseEntity.status(HttpStatus.OK)
                .body(new ApiResponse<>("Appointment interview updated successfully", result));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable UUID id) {
        log.info("[AppointmentInterviewController] action=delete - start, id={}", id);
        appointmentInterviewService.delete(id);
        log.info("[AppointmentInterviewController] action=delete - success, id={}", id);
        return ResponseEntity.status(HttpStatus.OK)
                .body(new ApiResponse<>("Appointment interview deleted successfully"));
    }
}
