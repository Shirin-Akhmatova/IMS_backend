package kg.nurtelecom.qa.ims.mapper;

import kg.nurtelecom.qa.ims.dto.request.DepartmentRequestDto;
import kg.nurtelecom.qa.ims.dto.request.InterviewCreateRequestDto;
import kg.nurtelecom.qa.ims.dto.request.InterviewUpdateRequestDto;
import kg.nurtelecom.qa.ims.dto.response.AppointmentInterviewResponseDto;
import kg.nurtelecom.qa.ims.dto.response.CandidateResponseDto;
import kg.nurtelecom.qa.ims.dto.response.DepartmentResponseDto;
import kg.nurtelecom.qa.ims.dto.response.InterviewResponseDto;
import kg.nurtelecom.qa.ims.model.AppointmentInterview;
import kg.nurtelecom.qa.ims.model.Candidate;
import kg.nurtelecom.qa.ims.model.Department;
import kg.nurtelecom.qa.ims.model.Interview;

import java.util.ArrayList;
import java.util.List;

public class InterviewMapper {

    public static Interview toEntity(InterviewCreateRequestDto request, AppointmentInterview appointmentInterview){

        Interview interview = new Interview();
        interview.setAppointmentInterview(appointmentInterview);
//        interview.setCandidate(appointmentInterview.getCandidate());
        interview.setCame(request.came());
        interview.setNote(request.note());
        interview.setInterviewScore((request.interviewScore()));
        interview.setDeleted(false);

        return interview;
    }

    public static InterviewResponseDto toDto(Interview interview){


        CandidateResponseDto candidateResponseDto = null;
        if(interview.getCandidate() != null) {

            Candidate candidate = interview.getCandidate();
            candidateResponseDto = new CandidateResponseDto(
                    candidate.getId(),
                    candidate.getSurname(),
                    candidate.getName(),
                    candidate.getPatronymic(),
                    candidate.getAge(),
                    candidate.getPhoneNumber(),
                    candidate.getLoginTelegram(),
                    candidate.getEmail(),
                    candidate.getCity(),
                    candidate.getCitizenship(),
                    candidate.isStudent(),
                    candidate.getUniversity(),
                    candidate.getSpecialization(),
                    candidate.getItExperience(),
                    candidate.getPlaceOfWork(),
                    candidate.getInternInformation(),
                    candidate.getReasonOfChoice(),
                    candidate.getFindOutAbout(),
                    candidate.getKnowledgeOfLanguages(),
                    candidate.getGithubUrl(),
                    candidate.getItExpDepartment(),
                    candidate.getCreatedAt(),
                    candidate.getUpdatedAt(),
                    candidate.getDepartmentId()
            );
        }

        AppointmentInterviewResponseDto appointmentInterviewResponseDto = null;
        if(interview.getAppointmentInterview() != null){
            AppointmentInterview appointmentInterview = interview.getAppointmentInterview();
            appointmentInterviewResponseDto = new AppointmentInterviewResponseDto(
                    appointmentInterview.getId(),
                    appointmentInterview.getDeleted(),
                    appointmentInterview.getCreatedAt(),
                    appointmentInterview.getUpdatedAt(),
                    appointmentInterview.getCandidateId(),
                    appointmentInterview.getNumberId()
            );
        }

        return new InterviewResponseDto(
                interview.getId(),
                interview.getNote(),
                interview.getCame(),
                interview.getInterviewScore(),
                candidateResponseDto,
                appointmentInterviewResponseDto,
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
