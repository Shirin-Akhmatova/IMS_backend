package kg.nurtelecom.qa.ims.controller;

import jakarta.validation.Valid;
import kg.nurtelecom.qa.ims.dto.request.InterviewCreateRequestDto;
import kg.nurtelecom.qa.ims.dto.request.InterviewUpdateRequestDto;
import kg.nurtelecom.qa.ims.dto.response.ApiResponse;
import kg.nurtelecom.qa.ims.dto.response.InterviewResponseDto;
import kg.nurtelecom.qa.ims.model.AppointmentInterview;
import kg.nurtelecom.qa.ims.service.InterviewService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/interview")
public class InterviewController {

    private static final Logger log = LoggerFactory.getLogger(InterviewController.class);
    private final InterviewService interviewService;

    public InterviewController(InterviewService interviewService) {
        this.interviewService = interviewService;
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<InterviewResponseDto>>> getAll(){
        log.info("GET /api/interview - Fetching all interviews");
        return ResponseEntity.status(HttpStatus.OK)
                .body(new ApiResponse<>("Interviews retrieved successfully", interviewService.getAll()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<InterviewResponseDto>> getById(@PathVariable UUID id){
        log.info("GET /api/interview/{} - Fetching interview by id", id);
        return ResponseEntity.status(HttpStatus.OK)
                .body(new ApiResponse<>("Interview found", interviewService.getById(id)));
    }

    @GetMapping("/candidate/{candidateId}")
    public ResponseEntity<ApiResponse<List<InterviewResponseDto>>> getByCandidateId(@PathVariable UUID candidateId){
        log.info("GET /api/interview/candidate/{} - Fetching interviews for candidate", candidateId);
        return ResponseEntity.status(HttpStatus.OK)
                .body(new ApiResponse<>("List<InterviewResponseDto>", interviewService.getByCandidateId(candidateId) ));
    }

    @GetMapping("/appointment/{appointmentId}")
    public ResponseEntity<ApiResponse<List<InterviewResponseDto> >> getByAppointmentId(@PathVariable UUID appointmentId){
        log.info("GET /api/interview/appointment/{} - Fetching interviews for appointment", appointmentId);
        return ResponseEntity.status(HttpStatus.OK)
                .body(new ApiResponse<>("Interviews retrieved by appointment successfully", interviewService.getByAppointmentInterviewId(appointmentId)));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<InterviewResponseDto>> create(@Valid @RequestBody InterviewCreateRequestDto dto){
        log.info("POST /api/interview - Creating interview for appointment: {}", dto.appointmentInterviewId());
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new ApiResponse<>("Interview created successfully", interviewService.create(dto)));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<InterviewResponseDto>> update(@PathVariable UUID id, @RequestBody InterviewUpdateRequestDto dto){
        log.info("PUT /api/interview/{} - Updating interview", id);
        return ResponseEntity.status(HttpStatus.OK)
                .body(new ApiResponse<>("Interview created successfully", interviewService.update(id, dto)));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable UUID id){
        log.info("DELETE /api/interview/{} - Deleting interview", id);
        interviewService.delete(id);
        return ResponseEntity.status(HttpStatus.OK)
                .body(new ApiResponse<>("Interview deleted successfully"));
    }

}
