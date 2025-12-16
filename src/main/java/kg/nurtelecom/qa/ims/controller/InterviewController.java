package kg.nurtelecom.qa.ims.controller;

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

@RestController
@RequestMapping("/api/interview")
public class InterviewController {

    private final InterviewService interviewService;

    public InterviewController(InterviewService interviewService) {
        this.interviewService = interviewService;
    }


    @PostMapping
    public InterviewResponseDto createInterview(@RequestBody InterviewCreateRequestDto dto){
        return interviewService.createInterview(dto);
    }

    @GetMapping("/{id}")
    public InterviewResponseDto getById(@PathVariable Long id){
        return interviewService.getById(id);
    }

    @GetMapping("/candidate/{candidateId}")
    public List<InterviewResponseDto> getByCandidateId(@PathVariable Long candidateId){
        return interviewService.getByCandidateId(candidateId);
    }

    @GetMapping("/appointment/{appointmentId}")
    public List<InterviewResponseDto> getByAppointmentId(@PathVariable Long appointmentId){
        return interviewService.getByAppointmentInterviewId(appointmentId);
    }

    @GetMapping
    public List<InterviewResponseDto> getAllInterviews(){
        return interviewService.getAllInterviews();
    }

    @PutMapping("/{id}")
    public InterviewResponseDto updateInterview(@PathVariable Long id, InterviewUpdateRequestDto dto){
        return interviewService.updateInterview(id, dto);
    }

    @DeleteMapping("/id")
    public void deleteInterview(@PathVariable Long id){
        interviewService.deleteInterview(id);
    }


}
