package kg.nurtelecom.qa.ims.service.impl;

import kg.nurtelecom.qa.ims.dto.request.InterviewCreateRequestDto;
import kg.nurtelecom.qa.ims.dto.request.InterviewUpdateRequestDto;
import kg.nurtelecom.qa.ims.dto.response.InterviewResponseDto;
import kg.nurtelecom.qa.ims.mapper.InterviewMapper;
import kg.nurtelecom.qa.ims.model.AppointmentInterview;
import kg.nurtelecom.qa.ims.model.Interview;
import kg.nurtelecom.qa.ims.repository.AppointmentInterviewDao;
import kg.nurtelecom.qa.ims.repository.InterviewDao;
import kg.nurtelecom.qa.ims.service.InterviewService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class InterviewServiceImpl implements InterviewService {

    final private InterviewDao interviewDao;
    private final AppointmentInterviewDao appointmentInterviewDao;

    public InterviewServiceImpl(InterviewDao interviewDao, AppointmentInterviewDao appointmentInterviewDao) {
        this.interviewDao = interviewDao;
        this.appointmentInterviewDao = appointmentInterviewDao;
    }

    @Override
    public List<InterviewResponseDto> getAll() {
        return InterviewMapper.toDtoList(interviewDao.findAll());
    }


    @Override
    public InterviewResponseDto getById(UUID id) {
        Interview interview = interviewDao.findById(id)
                .orElseThrow(() -> new RuntimeException("Interview not found with id: " + id));

        return InterviewMapper.toDto(interview);
    }

    @Override
    public List<InterviewResponseDto> getByCandidateId(UUID candidateId) {
        return  InterviewMapper.toDtoList(interviewDao.findByCandidateId(candidateId));
    }

    @Override
    public List<InterviewResponseDto> getByAppointmentInterviewId(UUID appointmentInterviewId) {
          return InterviewMapper.toDtoList(interviewDao.findByAppointmentInterviewId(appointmentInterviewId));
    }

    @Override
    public InterviewResponseDto create(InterviewCreateRequestDto dto) {
        AppointmentInterview appointmentInterview = appointmentInterviewDao
                .findById(dto.appointmentInterviewId())
                .orElseThrow(() -> new RuntimeException("Appointment interview with id " + dto.appointmentInterviewId() + " not found"));

        UUID candidateId = appointmentInterview.getCandidateId();

        Interview interview = interviewDao.save(InterviewMapper.toEntity(dto, candidateId));
        return InterviewMapper.toDto(interview);
    }


    @Override
    public InterviewResponseDto update(UUID id, InterviewUpdateRequestDto dto) {
        Interview interview = interviewDao.findById(id)
                .orElseThrow(() -> new RuntimeException("Interview with id " + id + " not found"));

        InterviewMapper.updateEntityFromRequest(interview, dto);
        return InterviewMapper.toDto(interviewDao.update(interview));

    }

    @Override
    public void delete(UUID id) {
        Interview interview = interviewDao.findById(id)
                .orElseThrow(() -> new RuntimeException("Department not found with id: " + id));

        interviewDao.deleteById(id);

    }
}
