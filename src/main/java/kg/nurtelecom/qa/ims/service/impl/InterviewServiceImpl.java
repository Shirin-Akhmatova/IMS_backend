package kg.nurtelecom.qa.ims.service.impl;

import kg.nurtelecom.qa.ims.dto.request.InterviewCreateRequestDto;
import kg.nurtelecom.qa.ims.dto.request.InterviewUpdateRequestDto;
import kg.nurtelecom.qa.ims.dto.response.InterviewResponseDto;
import kg.nurtelecom.qa.ims.mapper.InterviewMapper;
import kg.nurtelecom.qa.ims.model.AppointmentInterview;
import kg.nurtelecom.qa.ims.model.Department;
import kg.nurtelecom.qa.ims.model.Interview;
import kg.nurtelecom.qa.ims.repository.AppointmentInterviewRepository;
import kg.nurtelecom.qa.ims.repository.InterviewDao;
import kg.nurtelecom.qa.ims.service.InterviewService;
import org.springframework.stereotype.Service;

import javax.swing.*;
import java.util.List;

@Service
public class InterviewServiceImpl implements InterviewService {

    final private InterviewDao interviewDao;
    private final AppointmentInterviewRepository appointmentInterviewRepository;

    public InterviewServiceImpl(InterviewDao interviewDao, AppointmentInterviewRepository appointmentInterviewRepository) {
        this.interviewDao = interviewDao;
        this.appointmentInterviewRepository = appointmentInterviewRepository;
    }

    @Override
    public InterviewResponseDto createInterview(InterviewCreateRequestDto dto) {
        AppointmentInterview appointmentInterview = appointmentInterviewRepository
                .findById(dto.appointmentInterviewId())
                .orElseThrow(() -> new RuntimeException("Appointment interview with id " + dto.appointmentInterviewId() + " not found"));

        Long candidateId = appointmentInterview.getCandidateId();
        Interview interview = interviewDao.save(InterviewMapper.toEntity(dto, candidateId));
        return InterviewMapper.toDto(interview);
    }

    @Override
    public InterviewResponseDto getById(Long id) {
        Interview interview = interviewDao.findById(id)
                .orElseThrow(() -> new RuntimeException("Interview not found with id: " + id));

        return InterviewMapper.toDto(interview);
    }

    @Override
    public List<InterviewResponseDto> getByCandidateId(Long candidateId) {
        return  InterviewMapper.toDtoList(interviewDao.findByCandidateId(candidateId));
    }

    @Override
    public List<InterviewResponseDto> getByAppointmentInterviewId(Long appointmentInterviewId) {
          return InterviewMapper.toDtoList(interviewDao.findByAppointmentInterviewId(appointmentInterviewId));


    }

    @Override
    public List<InterviewResponseDto> getAllInterviews() {
        return InterviewMapper.toDtoList(interviewDao.findAll());
    }

    @Override
    public InterviewResponseDto updateInterview(Long id, InterviewUpdateRequestDto dto) {
        Interview interview = interviewDao.findById(id)
                .orElseThrow(() -> new RuntimeException("Interview with id " + id + " not found"));

        InterviewMapper.updateEntityFromRequest(interview, dto);
        return InterviewMapper.toDto(interviewDao.update(interview));

    }

    @Override
    public void deleteInterview(Long id) {
        Interview interview = interviewDao.findById(id)
                .orElseThrow(() -> new RuntimeException("Department not found with id: " + id));

        interviewDao.deleteById(id);

    }
}
