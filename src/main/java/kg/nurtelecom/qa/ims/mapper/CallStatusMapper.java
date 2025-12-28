package kg.nurtelecom.qa.ims.mapper;

import kg.nurtelecom.qa.ims.dto.request.CallStatusRequestDto;
import kg.nurtelecom.qa.ims.dto.response.CallStatusResponseDto;
import kg.nurtelecom.qa.ims.model.CallStatus;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class CallStatusMapper {

    public static CallStatusResponseDto toDto(CallStatus callStatus) {
        return new CallStatusResponseDto(
                callStatus.getId(),
                callStatus.getName(),
                callStatus.getCreatedAt(),
                callStatus.getUpdatedAt()
        );
    }

    public static List<CallStatusResponseDto> toDtoList(List<CallStatus> callStatusList) {
        List<CallStatusResponseDto> dtoList = new ArrayList<>();
        for (CallStatus callStatus : callStatusList) {
            dtoList.add(toDto(callStatus));
        }
        return dtoList;
    }

    public static CallStatus toEntity(CallStatusRequestDto callStatusRequestDto) {
        CallStatus callStatus = new CallStatus();

        callStatus.setName(callStatusRequestDto.name());
        return callStatus;
    }

    public static CallStatus updateEntityFromRequest(CallStatusRequestDto dto,  CallStatus callStatus) {
        callStatus.setName(dto.name());
        return callStatus;
    }

}
