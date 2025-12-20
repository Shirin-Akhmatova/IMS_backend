package kg.nurtelecom.qa.ims.mapper;

import kg.nurtelecom.qa.ims.dto.request.InterviewCreateRequestDto;
import kg.nurtelecom.qa.ims.dto.request.InterviewUpdateRequestDto;
import kg.nurtelecom.qa.ims.dto.response.AppointmentInterviewResponseDto;
import kg.nurtelecom.qa.ims.dto.response.CandidateResponseDto;
import kg.nurtelecom.qa.ims.dto.response.InterviewResponseDto;
import kg.nurtelecom.qa.ims.model.AppointmentInterview;
import kg.nurtelecom.qa.ims.model.Candidate;
import kg.nurtelecom.qa.ims.model.Interview;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class InterviewMapper {

    public static Interview toEntity(InterviewCreateRequestDto request, UUID candidateId){

        Interview interview = new Interview();
        interview.setAppointmentInterviewId(request.appointmentInterviewId());
        interview.setCandidateId(candidateId);
        interview.setCame(request.came());
        interview.setNote(request.note());
        interview.setInterviewScore((request.interviewScore()));
        interview.setDeleted(false);

        return interview;
    }

    public static InterviewResponseDto toDto(Interview interview){

        return new InterviewResponseDto(
                interview.getId(),
                interview.getNote(),
                interview.getCame(),
                interview.getInterviewScore(),
                interview.getCandidateId(),
                interview.getAppointmentInterviewId(),
                interview.getCreatedAt(),
                interview.getUpdatedAt()
        );
    }

    public static List<InterviewResponseDto> toDtoList(List<Interview> interviews){
        List<InterviewResponseDto> dtoList = new ArrayList<>();

        for(Interview interview : interviews){
            dtoList.add(toDto(interview));
        }
        return dtoList;
    }

    public static void updateEntityFromRequest(Interview interview, InterviewUpdateRequestDto dto) {
        if (dto.came() != null) {
            interview.setCame(dto.came());
        }
        if (dto.note() != null) {
            interview.setNote(dto.note());
        }
        if (dto.interviewScore() != null) {
            interview.setInterviewScore(dto.interviewScore());
        }
    }

    }
