package kg.nurtelecom.qa.ims.mapper;

import kg.nurtelecom.qa.ims.dto.request.MakingPhoneCallRequestDto;
import kg.nurtelecom.qa.ims.dto.response.MakingPhoneCallResponseDto;
import kg.nurtelecom.qa.ims.model.MakingPhoneCall;

import java.util.ArrayList;
import java.util.List;

public class MakingPhoneCallMapper {

    public static List<MakingPhoneCallResponseDto> toDtoList(List<MakingPhoneCall> makingPhoneCalls) {
        List<MakingPhoneCallResponseDto> dtoList = new ArrayList();

        for (MakingPhoneCall mpc : makingPhoneCalls) {
            dtoList.add(toDto(mpc));
        }
        return dtoList;
    }

    public static MakingPhoneCallResponseDto toDto(MakingPhoneCall makingPhoneCall) {
        return new MakingPhoneCallResponseDto(
                makingPhoneCall.getId(),
                makingPhoneCall.getCallCount(),
                makingPhoneCall.getNote(),
                makingPhoneCall.getCreatedAt(),
                makingPhoneCall.getUpdatedAt(),
                CandidateMapper.toDto(makingPhoneCall.getCandidate()),
                SelectionTestMapper.toDto(makingPhoneCall.getSelectionTest()),
                CallStatusMapper.toDto(makingPhoneCall.getCallStatus())
        );
    }

    public static MakingPhoneCall toEntity(MakingPhoneCallRequestDto mPCRDto) {
        MakingPhoneCall mPC = new MakingPhoneCall();
        return updateEntityFromRequest(mPCRDto, mPC);
    }

    public static MakingPhoneCall updateEntityFromRequest(MakingPhoneCallRequestDto mPCRDto, MakingPhoneCall mPC) {
        mPC.setId(mPCRDto.candidateId());
        mPC.setCallCount(mPCRDto.callCount());
        mPC.setNote(mPCRDto.note());
        return mPC;
    }

}
