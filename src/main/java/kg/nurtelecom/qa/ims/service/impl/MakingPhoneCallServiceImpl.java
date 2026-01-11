package kg.nurtelecom.qa.ims.service.impl;

import kg.nurtelecom.qa.ims.dto.request.MakingPhoneCallRequestDto;
import kg.nurtelecom.qa.ims.dto.response.MakingPhoneCallResponseDto;
import kg.nurtelecom.qa.ims.mapper.MakingPhoneCallMapper;
import kg.nurtelecom.qa.ims.model.CallStatus;
import kg.nurtelecom.qa.ims.model.Candidate;
import kg.nurtelecom.qa.ims.model.MakingPhoneCall;
import kg.nurtelecom.qa.ims.model.SelectionTest;
import kg.nurtelecom.qa.ims.repository.CallStatusDao;
import kg.nurtelecom.qa.ims.repository.CandidateDao;
import kg.nurtelecom.qa.ims.repository.MakingPhoneCallDao;
import kg.nurtelecom.qa.ims.repository.SelectionTestDao;
import kg.nurtelecom.qa.ims.service.MakingPhoneCallService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
public class MakingPhoneCallServiceImpl implements MakingPhoneCallService {

    private final MakingPhoneCallDao mPCRDao;
    private final CandidateDao candidateDao;
    private final SelectionTestDao selectionTestDao;
    private final CallStatusDao callStatusDao;

    public MakingPhoneCallServiceImpl(MakingPhoneCallDao mPCRDao,
                                      CandidateDao candidateDao,
                                      SelectionTestDao selectionTestDao,
                                      CallStatusDao callStatusDao) {
        this.mPCRDao = mPCRDao;
        this.candidateDao = candidateDao;
        this.selectionTestDao = selectionTestDao;
        this.callStatusDao = callStatusDao;
    }

    @Override
    public List<MakingPhoneCallResponseDto> getAll() {
        List<MakingPhoneCall> mPCRs = mPCRDao.findAll();
        return MakingPhoneCallMapper.toDtoList(mPCRs);
    }

    @Override
    public MakingPhoneCallResponseDto getById(UUID id) {
        MakingPhoneCall mPRC = mPCRDao.findById(id)
                .orElseThrow(() -> new RuntimeException("Making Phone Call Not Found!"));
        return MakingPhoneCallMapper.toDto(mPRC);
    }

    @Override
    public MakingPhoneCallResponseDto create(MakingPhoneCallRequestDto dto) {
        MakingPhoneCall mPCR = MakingPhoneCallMapper.toEntity(dto);

        Candidate candidate = candidateDao.findById(dto.candidateId())
                .orElseThrow(() -> new RuntimeException("Candidate Not Found!" +  dto.candidateId()));
        mPCR.setCandidate(candidate);

        SelectionTest selectionTest = selectionTestDao.findById(dto.selectionTestId())
                .orElseThrow(() -> new RuntimeException("Selection Test Not Found!" +  dto.selectionTestId()));
        mPCR.setSelectionTest(selectionTest);

        CallStatus callStatus = callStatusDao.findById(dto.callStatusId())
                .orElseThrow(() -> new RuntimeException("Call Status Not Found!" +  dto.callStatusId()));
        mPCR.setCallStatus(callStatus);

        mPCR.setCreatedAt(LocalDateTime.now());
        mPCR.setUpdatedAt(LocalDateTime.now());
        mPCR.setDeleted(false);

        MakingPhoneCall saved = mPCRDao.save(mPCR);

        return MakingPhoneCallMapper.toDto(saved);

    }

    @Override
    public MakingPhoneCallResponseDto update(UUID id, MakingPhoneCallRequestDto dto) {
        MakingPhoneCall mPC = mPCRDao.findById(id)
                .orElseThrow(() -> new RuntimeException("Making Phone Call Not Found!" +  id));

        MakingPhoneCallMapper.updateEntityFromRequest(dto, mPC);
        mPC.setUpdatedAt(LocalDateTime.now());

        MakingPhoneCall updated = mPCRDao.update(mPC);

        return MakingPhoneCallMapper.toDto(updated);
    }

    @Override
    public void deleteById(UUID id) { mPCRDao.deleteById(id); }

    @Override
    public void deleteAll() { mPCRDao.deleteAll(); }

}
