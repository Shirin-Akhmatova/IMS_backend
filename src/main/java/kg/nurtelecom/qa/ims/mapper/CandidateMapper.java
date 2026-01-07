package kg.nurtelecom.qa.ims.mapper;

import kg.nurtelecom.qa.ims.dto.response.CandidateResponseDto;
import kg.nurtelecom.qa.ims.dto.request.CandidateRequestDto;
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
        System.out.println("Это внутрь МАППЕРА" + candidate.getDepartment());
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
                DepartmentMapper.toDto(candidate.getDepartment())

        );
    }

    public static Candidate toEntity(CandidateRequestDto dto) {
        Candidate candidate = new Candidate();
        candidate.setSurname(dto.surname());
        candidate.setName(dto.name());
        candidate.setPatronymic(dto.patronymic());
        candidate.setAge(dto.age());
        candidate.setPhoneNumber(dto.phoneNumber());
        candidate.setLoginTelegram(dto.loginTelegram());
        candidate.setEmail(dto.email());
        candidate.setCity(dto.city());
        candidate.setCitizenship(dto.citizenship());
        candidate.setStudent(dto.isStudent());
        candidate.setUniversity(dto.university());
        candidate.setSpecialization(dto.specialization());
        candidate.setItExperience(dto.itExperience());
        candidate.setPlaceOfWork(dto.placeOfWork());
        candidate.setInternInformation(dto.internInformation());
        candidate.setReasonOfChoice(dto.reasonOfChoice());
        candidate.setFindOutAbout(dto.findOutAbout());
        candidate.setKnowledgeOfLanguages(dto.knowledgeOfLanguages());
        candidate.setGithubUrl(dto.githubUrl());
        candidate.setItExpDepartment(dto.itExpDepartment());
        return candidate;
    }

    public static Candidate updateEntityFromRequest(CandidateRequestDto dto, Candidate candidate) {
        candidate.setSurname(dto.surname());
        candidate.setName(dto.name());
        candidate.setPatronymic(dto.patronymic());
        candidate.setAge(dto.age());
        candidate.setPhoneNumber(dto.phoneNumber());
        candidate.setLoginTelegram(dto.loginTelegram());
        candidate.setEmail(dto.email());
        candidate.setCity(dto.city());
        candidate.setCitizenship(dto.citizenship());
        candidate.setStudent(dto.isStudent());
        candidate.setUniversity(dto.university());
        candidate.setSpecialization(dto.specialization());
        candidate.setItExperience(dto.itExperience());
        candidate.setPlaceOfWork(dto.placeOfWork());
        candidate.setInternInformation(dto.internInformation());
        candidate.setReasonOfChoice(dto.reasonOfChoice());
        candidate.setFindOutAbout(dto.findOutAbout());
        candidate.setKnowledgeOfLanguages(dto.knowledgeOfLanguages());
        candidate.setGithubUrl(dto.githubUrl());
        candidate.setItExpDepartment(dto.itExpDepartment());
        return candidate;
    }

}
