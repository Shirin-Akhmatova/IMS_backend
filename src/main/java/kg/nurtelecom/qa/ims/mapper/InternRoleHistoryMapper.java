package kg.nurtelecom.qa.ims.mapper;

import kg.nurtelecom.qa.ims.dto.request.InternRoleHistoryAssignRequestDto;
import kg.nurtelecom.qa.ims.dto.request.InternRoleHistoryEndRequestDto;
import kg.nurtelecom.qa.ims.dto.response.InternRoleHistoryResponseDto;
import kg.nurtelecom.qa.ims.model.InternRoleHistory;

import java.util.ArrayList;
import java.util.List;

public class InternRoleHistoryMapper {

    public static InternRoleHistory toEntity(InternRoleHistoryAssignRequestDto request){
        InternRoleHistory internRoleHistory = new InternRoleHistory();

        internRoleHistory.setInternId(request.internId());
        internRoleHistory.setInternRoleId(request.internRoleId());
        internRoleHistory.setStartTime(request.startTime());
        internRoleHistory.setEndTime(null);
        internRoleHistory.setDeleted(false);

        return internRoleHistory;
    }

    public static InternRoleHistoryResponseDto toDto(InternRoleHistory internRoleHistory){
        return new InternRoleHistoryResponseDto(
                internRoleHistory.getId(),
                internRoleHistory.getInternId(),
                internRoleHistory.getInternRoleId(),
                internRoleHistory.getStartTime(),
                internRoleHistory.getEndTime(),
                internRoleHistory.getCreatedAt(),
                internRoleHistory.getUpdatedAt(),
                internRoleHistory.getEndTime() == null
        );
    }

    public static List<InternRoleHistoryResponseDto> toDtoList(List<InternRoleHistory> internRoleHistories){
        List<InternRoleHistoryResponseDto> dtoList = new ArrayList<>();

        for(InternRoleHistory internRoleHistory : internRoleHistories){
            dtoList.add(toDto(internRoleHistory));
        }
        return dtoList;
    }

    public static void endRole(InternRoleHistory internRoleHistory, InternRoleHistoryEndRequestDto request){
        if (request.endTime().isBefore(internRoleHistory.getStartTime())) {
            throw new IllegalArgumentException(
                    "End time must be after start time: " + internRoleHistory.getStartTime());
        }
        internRoleHistory.setEndTime(request.endTime());
    }
}
