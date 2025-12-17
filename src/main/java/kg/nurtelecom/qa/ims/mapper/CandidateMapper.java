package kg.nurtelecom.qa.ims.mapper;

import kg.nurtelecom.qa.ims.dto.response.CandidateResponseDto;
import kg.nurtelecom.qa.ims.model.Candidate;

import java.util.ArrayList;
import java.util.List;

public class CandidateMapper {

    public static List<CandidateResponseDto> toDtoList(List<Candidate> candidates) {
        List<CandidateResponseDto> dtoList = new ArrayList<>();

        for (Candidate candidate : candidates) {
            dtoList.add(toDto(candidate));
        }
        return dtoList;
    }

    public static CandidateResponseDto toDto(Candidate candidate) {
        return new CandidateResponseDto(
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
}
