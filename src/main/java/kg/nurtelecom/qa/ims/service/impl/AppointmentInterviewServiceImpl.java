package kg.nurtelecom.qa.ims.service.impl;

import kg.nurtelecom.qa.ims.dto.request.AppointmentInterviewRequestDto;
import kg.nurtelecom.qa.ims.dto.response.AppointmentInterviewResponseDto;
import kg.nurtelecom.qa.ims.exception.EntityNotFoundException;
import kg.nurtelecom.qa.ims.mapper.AppointmentInterviewMapper;
import kg.nurtelecom.qa.ims.model.AppointmentInterview;
import kg.nurtelecom.qa.ims.repository.AppointmentInterviewDao;
import kg.nurtelecom.qa.ims.service.AppointmentInterviewService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@Transactional
public class AppointmentInterviewServiceImpl implements AppointmentInterviewService {

    private static final Logger log = LoggerFactory.getLogger(AppointmentInterviewServiceImpl.class);

    private final AppointmentInterviewDao appointmentInterviewDao;

    public AppointmentInterviewServiceImpl(AppointmentInterviewDao appointmentInterviewDao) {
        this.appointmentInterviewDao = appointmentInterviewDao;
    }

    @Override
    public List<AppointmentInterviewResponseDto> getAll() {
        log.info("[AppointmentInterviewService] action=getAll - start");
        List<AppointmentInterviewResponseDto> result =
                AppointmentInterviewMapper.toDtoList(appointmentInterviewDao.findAll());
        log.info("[AppointmentInterviewService] action=getAll - success, count={}", result.size());
        return result;
    }

    @Override
    public AppointmentInterviewResponseDto getById(UUID id) {
        log.info("[AppointmentInterviewService] action=getById - start, id={}", id);

        AppointmentInterview entity = appointmentInterviewDao.findById(id)
                .orElseThrow(() -> {
                    log.warn("[AppointmentInterviewService] action=getById - not_found, id={}", id);
                    return new EntityNotFoundException("AppointmentInterview not found", id);
                });

        log.info("[AppointmentInterviewService] action=getById - success, id={}", id);
        return AppointmentInterviewMapper.toDto(entity);
    }

    @Override
    public AppointmentInterviewResponseDto create(AppointmentInterviewRequestDto dto) {
        log.info("[AppointmentInterviewService] action=create - start, candidateId={}, numberId={}",
                dto.candidateId(), dto.numberId());

        AppointmentInterview saved = appointmentInterviewDao.insert(AppointmentInterviewMapper.toEntity(dto));

        log.info("[AppointmentInterviewService] action=create - success, id={}", saved.getId());
        return AppointmentInterviewMapper.toDto(saved);
    }

    @Override
    public AppointmentInterviewResponseDto update(UUID id, AppointmentInterviewRequestDto dto) {
        log.info("[AppointmentInterviewService] action=update - start, id={}", id);

        AppointmentInterview current = appointmentInterviewDao.findById(id)
                .orElseThrow(() -> {
                    log.warn("[AppointmentInterviewService] action=update - not_found, id={}", id);
                    return new EntityNotFoundException("AppointmentInterview not found", id);
                });

        AppointmentInterviewMapper.updateEntityFromRequest(current, dto);
        AppointmentInterview updated = appointmentInterviewDao.update(id, current);

        log.info("[AppointmentInterviewService] action=update - success, id={}", id);
        return AppointmentInterviewMapper.toDto(updated);
    }

    @Override
    public void delete(UUID id) {
        log.info("[AppointmentInterviewService] action=delete - start, id={}", id);

        appointmentInterviewDao.findById(id)
                .orElseThrow(() -> {
                    log.warn("[AppointmentInterviewService] action=delete - not_found, id={}", id);
                    return new EntityNotFoundException("AppointmentInterview not found", id);
                });

        appointmentInterviewDao.delete(id);
        log.info("[AppointmentInterviewService] action=delete - success, id={}", id);
    }
}
