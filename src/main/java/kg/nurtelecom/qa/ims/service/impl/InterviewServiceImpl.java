package kg.nurtelecom.qa.ims.service.impl;

import kg.nurtelecom.qa.ims.dto.request.InterviewCreateRequestDto;
import kg.nurtelecom.qa.ims.dto.request.InterviewUpdateRequestDto;
import kg.nurtelecom.qa.ims.dto.response.InterviewResponseDto;
import kg.nurtelecom.qa.ims.exception.EntityNotFoundException;
import kg.nurtelecom.qa.ims.mapper.InterviewMapper;
import kg.nurtelecom.qa.ims.model.AppointmentInterview;
import kg.nurtelecom.qa.ims.model.Candidate;
import kg.nurtelecom.qa.ims.model.Interview;
import kg.nurtelecom.qa.ims.repository.AppointmentInterviewDao;
import kg.nurtelecom.qa.ims.repository.CandidateDao;
import kg.nurtelecom.qa.ims.repository.InterviewDao;
import kg.nurtelecom.qa.ims.service.InterviewService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class InterviewServiceImpl implements InterviewService {

    private static final Logger log = LoggerFactory.getLogger(InterviewServiceImpl.class);
    private final InterviewDao interviewDao;
    private final AppointmentInterviewDao appointmentInterviewDao;
    private final CandidateDao candidateDao;

    public InterviewServiceImpl(InterviewDao interviewDao, AppointmentInterviewDao appointmentInterviewDao, CandidateDao candidateDao) {
        this.interviewDao = interviewDao;
        this.appointmentInterviewDao = appointmentInterviewDao;
        this.candidateDao = candidateDao;
    }

    @Override
    public List<InterviewResponseDto> getAll() {
        log.debug("Fetching all interviews");
        List<InterviewResponseDto> interviews = InterviewMapper.toDtoList(interviewDao.findAll());
        log.info("Retrieved {} interviews", interviews.size());
        return interviews;
    }


    @Override
    public InterviewResponseDto getById(UUID id) {
        log.debug("Fetching interview by id: {}", id);
        Interview interview = interviewDao.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Interview not found with id: ", id));
        log.info("Found interview: id={}", id);
        return InterviewMapper.toDto(interview);
    }

    @Override
    public List<InterviewResponseDto> getByCandidateId(UUID candidateId) {
        log.debug("Fetching interviews for candidate: {}", candidateId);
        List<InterviewResponseDto> interviews = InterviewMapper.toDtoList(interviewDao.findByCandidateId(candidateId));
        log.info("Retrieved {} interviews for candidate: {}", interviews.size(), candidateId);
        return interviews;
    }

    @Override
    public List<InterviewResponseDto> getByAppointmentInterviewId(UUID appointmentInterviewId) {
        log.debug("Fetching interviews for appointment: {}", appointmentInterviewId);
        List<InterviewResponseDto> interviews = InterviewMapper.toDtoList(interviewDao.findByAppointmentInterviewId(appointmentInterviewId));
        log.info("Retrieved {} interviews for appointment: {}", interviews.size(), appointmentInterviewId);
        return interviews;
    }

    @Override
    public InterviewResponseDto create(InterviewCreateRequestDto dto) {
        log.debug("Creating interview for appointment: {}", dto.appointmentInterviewId());
        AppointmentInterview appointmentInterview = appointmentInterviewDao
                .findById(dto.appointmentInterviewId())
                .orElseThrow(() -> new EntityNotFoundException("Appointment interview not found with id ", dto.appointmentInterviewId()));

        UUID candidateId = appointmentInterview.getCandidateId();
        Candidate candidate = candidateDao.findById(candidateId)
                        .orElseThrow(() -> new EntityNotFoundException("Candidate not found with id: ", candidateId));
        log.debug("Creating interview for candidate: {}", candidateId);

        Interview interview = InterviewMapper.toEntity(dto);
        interview.setCandidate(candidate);
        interview.setAppointmentInterview(appointmentInterview);
        Interview saved = interviewDao.save(interview);
        log.info("Interview created successfully: id={}, candidateId={}, appointmentId={}",
                interview.getId(), candidateId, dto.appointmentInterviewId());
        return InterviewMapper.toDto(saved);
    }


    @Override
    public InterviewResponseDto update(UUID id, InterviewUpdateRequestDto dto) {
        log.debug("Updating interview with id: {}", id);
        Interview interview = interviewDao.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Interview  not found with id ", id));

        InterviewMapper.updateEntityFromRequest(interview, dto);
        log.info("Interview updated successfully: id={}", id);
        return InterviewMapper.toDto(interviewDao.update(interview));

    }

    @Override
    public void delete(UUID id) {
        log.debug("Deleting interview with id: {}", id);
        Interview interview = interviewDao.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Interview not found with id: ", id));

        interviewDao.deleteById(id);
        log.info("Interview deleted successfully: id={}, candidateId={}",
                id, interview.getCandidate().getId());
    }
}
