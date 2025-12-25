package kg.nurtelecom.qa.ims.controller;

import jakarta.validation.Valid;
import kg.nurtelecom.qa.ims.dto.request.AppointmentInterviewRequestDto;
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
    public ResponseEntity<List<AppointmentInterviewResponseDto>> getAll() {
        return ResponseEntity.ok(appointmentInterviewService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<AppointmentInterviewResponseDto> getById(@PathVariable UUID id) {
        return ResponseEntity.ok(appointmentInterviewService.getById(id));
    }

    @PostMapping
    public ResponseEntity<AppointmentInterviewResponseDto> create(@Valid @RequestBody AppointmentInterviewRequestDto dto) {
        AppointmentInterviewResponseDto created = appointmentInterviewService.create(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @PutMapping("/{id}")
    public ResponseEntity<AppointmentInterviewResponseDto> update(
            @PathVariable UUID id,
            @Valid @RequestBody AppointmentInterviewRequestDto dto
    ) {
        return ResponseEntity.ok(appointmentInterviewService.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        appointmentInterviewService.delete(id);
        return ResponseEntity.noContent().build();
    }
}