package kg.nurtelecom.qa.ims.service.impl;

import kg.nurtelecom.qa.ims.dto.response.CallStatusResponseDto;
import kg.nurtelecom.qa.ims.mapper.CallStatusMapper;
import kg.nurtelecom.qa.ims.model.CallStatus;
import kg.nurtelecom.qa.ims.repository.CallStatusDao;
import kg.nurtelecom.qa.ims.repository.CandidateDao;
import kg.nurtelecom.qa.ims.service.CallStatusService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class CallStatusServiceImpl implements CallStatusService {

    private final CallStatusDao callStatusDao;

    public CallStatusServiceImpl(CallStatusDao callStatusDao) {
        this.callStatusDao = callStatusDao;
    }

    @Override
    public List<CallStatusResponseDto> getAll() {
        List<CallStatus> CallStatuses = callStatusDao.findAll();
        return CallStatusMapper.toDtoList(CallStatuses);
    }

    @Override
    public CallStatusResponseDto getById(UUID id) {
        CallStatus callStatus = callStatusDao.findById(id)
                .orElseThrow(() -> new RuntimeException("Call Status not found with id: " + id));

        return CallStatusMapper.toDto(callStatus);
    }
}
