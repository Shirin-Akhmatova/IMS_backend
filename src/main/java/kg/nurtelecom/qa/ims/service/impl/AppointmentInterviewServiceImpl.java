package kg.nurtelecom.qa.ims.service.impl;

import kg.nurtelecom.qa.ims.dto.request.AppointmentInterviewRequestDto;
import kg.nurtelecom.qa.ims.dto.response.AppointmentInterviewResponseDto;
import kg.nurtelecom.qa.ims.mapper.AppointmentInterviewMapper;
import kg.nurtelecom.qa.ims.model.AppointmentInterview;
import kg.nurtelecom.qa.ims.repository.AppointmentInterviewRepository;
import kg.nurtelecom.qa.ims.service.AppointmentInterviewService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@Transactional
public class AppointmentInterviewServiceImpl implements AppointmentInterviewService {

    private final AppointmentInterviewRepository appointmentInterviewRepository;

    public AppointmentInterviewServiceImpl(AppointmentInterviewRepository appointmentInterviewRepository) {
        this.appointmentInterviewRepository = appointmentInterviewRepository;
    }

    @Override
    public List<AppointmentInterviewResponseDto> getAll() {
        return AppointmentInterviewMapper.toDtoList(appointmentInterviewRepository.findAll());
    }

    @Override
    public AppointmentInterviewResponseDto getById(UUID id) {
        AppointmentInterview entity = appointmentInterviewRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("AppointmentInterview not found: " + id));
        return AppointmentInterviewMapper.toDto(entity);
    }

    @Override
    public AppointmentInterviewResponseDto create(AppointmentInterviewRequestDto dto) {
        if (dto.candidateId() == null) {
            throw new IllegalArgumentException("candidateId is required");
        }
        if (dto.numberId() == null) {
            throw new IllegalArgumentException("numberId is required");
        }

        AppointmentInterview saved =
                appointmentInterviewRepository.insert(AppointmentInterviewMapper.toEntity(dto));

        return AppointmentInterviewMapper.toDto(saved);
    }

    @Override
    public AppointmentInterviewResponseDto update(UUID id, AppointmentInterviewRequestDto dto) {
        AppointmentInterview current = appointmentInterviewRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("AppointmentInterview not found: " + id));

        AppointmentInterviewMapper.updateEntityFromRequest(current, dto);
        AppointmentInterview updated = appointmentInterviewRepository.update(id, current);
        return AppointmentInterviewMapper.toDto(updated);
    }

    @Override
    public void delete(UUID id) {
        appointmentInterviewRepository.softDelete(id);
    }
}
