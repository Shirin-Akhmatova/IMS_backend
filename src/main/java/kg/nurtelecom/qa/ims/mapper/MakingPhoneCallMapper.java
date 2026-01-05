package kg.nurtelecom.qa.ims.mapper;

import kg.nurtelecom.qa.ims.dto.request.MakingPhoneCallRequestDto;
import kg.nurtelecom.qa.ims.dto.response.MakingPhoneCallResponseDto;
import kg.nurtelecom.qa.ims.model.MakingPhoneCall;

import java.util.ArrayList;
import java.util.List;

public class MakingPhoneCallMapper {

    public List<MakingPhoneCallResponseDto> toDtoList(List<MakingPhoneCall> makingPhoneCalls) {
        List<MakingPhoneCallResponseDto> dtoList = new ArrayList();

        for (MakingPhoneCall mpc : makingPhoneCalls) {
            dtoList.add(toDto(mpc));
        }
        return dtoList;
    }

    public MakingPhoneCallResponseDto toDto(MakingPhoneCall makingPhoneCall) {
        return new MakingPhoneCallResponseDto(
                makingPhoneCall.getId(),
                makingPhoneCall.getCallCount(),
                makingPhoneCall.getNote(),
                makingPhoneCall.getCreatedAt(),
                makingPhoneCall.getUpdatedAt(),
                makingPhoneCall.getCandidateId(),
                makingPhoneCall.getSelectionTestId(),
                makingPhoneCall.getCallStatusId()
        );
    }

    public MakingPhoneCall toEntity(MakingPhoneCallRequestDto mPCRDto) {
        MakingPhoneCall mPC = new MakingPhoneCall();
        mPC.setId(mPCRDto.candidateId());
        mPC.setCallCount(mPCRDto.callCount());
        mPC.setNote(mPCRDto.note());
        mPC.setCandidateId(mPCRDto.candidateId());
        mPC.setSelectionTestId(mPCRDto.selectionTestId());
        mPC.setCallStatusId(mPCRDto.callStatusId());
        return mPC;
    }

    public MakingPhoneCall updateEntityFromRequest(MakingPhoneCallRequestDto mPCRDto, MakingPhoneCall mPC) {
        mPC.setId(mPCRDto.candidateId());
        mPC.setCallCount(mPCRDto.callCount());
        mPC.setNote(mPCRDto.note());
        mPC.setCandidateId(mPCRDto.candidateId());
        mPC.setSelectionTestId(mPCRDto.selectionTestId());
        mPC.setCallStatusId(mPCRDto.callStatusId());
        return mPC;
    }

}
