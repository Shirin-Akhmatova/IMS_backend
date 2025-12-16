package kg.nurtelecom.qa.ims.mapper;

import kg.nurtelecom.qa.ims.dto.request.AppointmentInterviewRequestDto;
import kg.nurtelecom.qa.ims.dto.response.AppointmentInterviewResponseDto;
import kg.nurtelecom.qa.ims.model.AppointmentInterview;

import java.util.ArrayList;
import java.util.List;

public class AppointmentInterviewMapper {

    public static AppointmentInterview toEntity(AppointmentInterviewRequestDto request) {
        AppointmentInterview app = new AppointmentInterview();
        app.setCandidateId(request.candidateId());
        app.setNumberId(request.numberId());
        app.setDeleted(request.deleted() != null ? request.deleted() : Boolean.FALSE);
        return app;
    }

    public static AppointmentInterviewResponseDto toDto(AppointmentInterview app) {
        return new AppointmentInterviewResponseDto(
                app.getId(),
                app.getDeleted(),
                app.getCreatedAt(),
                app.getUpdatedAt(),
                app.getCandidateId(),
                app.getNumberId()
        );
    }

    public static List<AppointmentInterviewResponseDto> toDtoList(List<AppointmentInterview> apps) {
        List<AppointmentInterviewResponseDto> dtoList = new ArrayList<>();
        for (AppointmentInterview app : apps) {
            dtoList.add(toDto(app));
        }
        return dtoList;
    }

    public static void updateEntityFromRequest(AppointmentInterview current, AppointmentInterviewRequestDto dto) {
        if (dto.candidateId() != null) current.setCandidateId(dto.candidateId());
        if (dto.numberId() != null) current.setNumberId(dto.numberId());
        if (dto.deleted() != null) current.setDeleted(dto.deleted());
    }
}