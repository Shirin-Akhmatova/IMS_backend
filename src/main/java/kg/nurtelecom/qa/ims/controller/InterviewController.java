package kg.nurtelecom.qa.ims.controller;

import jakarta.validation.Valid;
import kg.nurtelecom.qa.ims.dto.request.InterviewCreateRequestDto;
import kg.nurtelecom.qa.ims.dto.request.InterviewUpdateRequestDto;
import kg.nurtelecom.qa.ims.dto.response.InterviewResponseDto;
import kg.nurtelecom.qa.ims.model.AppointmentInterview;
import kg.nurtelecom.qa.ims.service.InterviewService;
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

    private final InterviewService interviewService;

    public InterviewController(InterviewService interviewService) {
        this.interviewService = interviewService;
    }



    @GetMapping
    public List<InterviewResponseDto> getAll(){
        return interviewService.getAll();
    }

    @GetMapping("/{id}")
    public InterviewResponseDto getById(@PathVariable UUID id){
        return interviewService.getById(id);
    }

    @GetMapping("/candidate/{candidateId}")
    public List<InterviewResponseDto> getByCandidateId(@PathVariable UUID candidateId){
        return interviewService.getByCandidateId(candidateId);
    }

    @GetMapping("/appointment/{appointmentId}")
    public List<InterviewResponseDto> getByAppointmentId(@PathVariable UUID appointmentId){
        return interviewService.getByAppointmentInterviewId(appointmentId);
    }

    @PostMapping
    public InterviewResponseDto create(@Valid @RequestBody InterviewCreateRequestDto dto){
        return interviewService.create(dto);
    }

    @PutMapping("/{id}")
    public InterviewResponseDto update(@PathVariable UUID id, @RequestBody InterviewUpdateRequestDto dto){
        return interviewService.update(id, dto);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable UUID id){
        interviewService.delete(id);
    }

}
